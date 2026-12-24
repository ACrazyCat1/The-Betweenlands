"""Bake the static pose of a 1.12 ModelRenderer hierarchy into block elements."""
from math import asin, atan2, cos, degrees, sin
from convert_entity_rendering import geometry, uncomment


def vector(values):
    return tuple(float(v.rstrip('fFdD')) for v in values)


def plus(a, b):
    return tuple(x + y for x, y in zip(a, b))


def apply(matrix, point):
    return tuple(sum(a * b for a, b in zip(row, point)) for row in matrix)


def multiply(left, right):
    return tuple(zip(*(apply(left, col) for col in zip(*right))))


def rotation(x, y, z):
    # ModelRenderer applies roll, yaw and pitch in that order.
    return multiply(((cos(z), -sin(z), 0), (sin(z), cos(z), 0), (0, 0, 1)),
                    multiply(((cos(y), 0, sin(y)), (0, 1, 0), (-sin(y), 0, cos(y))),
                             ((1, 0, 0), (0, cos(x), -sin(x)), (0, sin(x), cos(x)))))


def angles(matrix):
    y = asin(max(-1, min(1, -matrix[2][0])))
    if abs(cos(y)) < 1e-7:
        return 0, y, atan2(-matrix[0][1], matrix[1][1])
    return atan2(matrix[2][1], matrix[2][2]), y, atan2(matrix[1][0], matrix[0][0])


def rounded(values):
    return [round(v, 6) for v in values]


def elements(source, *, yaw=0, offset=(8, 24, 8), exclude=(), texture_size=None):
    _, parts, size = geometry(uncomment(source.read_text()), source.stem)
    # Some legacy renderers supplied a padded atlas size instead of the ModelBase dimensions.
    width, height = texture_size or (size["Width"], size["Height"])

    def pose(name):
        part = parts[name]
        position, transform = pose(part.parent) if part.parent else (offset, rotation(0, yaw, 0))
        x, y, z = vector(part.position)
        rx, ry, rz = vector(part.rotation)
        # Flip X and Y to move from the model's feet to the lower block corner.
        return plus(position, apply(transform, (-x, -y, z))), multiply(transform, rotation(-rx, -ry, rz))

    for name, part in parts.items():
        if any(token in name.lower() for token in exclude):
            continue
        origin, transform = pose(name)
        for cube in part.cubes:
            x, y, z, w, h, d, *inflate = vector(cube.values)
            center = plus(origin, apply(transform, (-x-w/2, -y-h/2, z+d/2)))
            radius = [v/2 + sum(inflate) for v in (w, h, d)]
            lower = rounded(a-b for a, b in zip(center, radius))
            upper = rounded(plus(center, radius))
            if min(lower) < -16 or max(upper) > 32:
                raise ValueError(f'{source.stem}.{name} exceeds block model bounds')
            u, v = cube.uv
            uv = dict(east=(u+d, v+d, u, v+d+h), west=(u+2*d+w, v+d, u+d+w, v+d+h),
                      up=(u+d, v+d, u+d+w, v), down=(u+d+w, v, u+d+2*w, v+d),
                      north=(u+d+w, v+d, u+d, v+d+h), south=(u+2*d+2*w, v+d, u+2*d+w, v+d+h))
            if cube.mirror:
                uv['east'], uv['west'] = uv['west'], uv['east']
                uv = {k: (c, b, a, e) for k, (a, b, c, e) in uv.items()}
            scale = [16/width, 16/height] * 2
            faces = {side: {'texture': '#skin', 'uv': rounded(a*b for a, b in zip(rect, scale))}
                     for side, rect in uv.items()}
            element = {'name': name, 'from': lower, 'to': upper, 'faces': faces}
            euler = rounded(map(degrees, angles(transform)))
            if any(euler):
                element['rotation'] = {'origin': rounded(center), 'axis': 'x', 'angle': 0,
                                       'thebetweenlands:euler_degrees': euler}
            yield element
