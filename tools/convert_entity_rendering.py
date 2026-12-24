#!/usr/bin/env python3
"""Extract strict 1.12 rendering patterns into isolated 1.21.1 Java candidates."""

import argparse
from dataclasses import dataclass, field
import json
from pathlib import Path
import re


BASE = "thebetweenlands.client.render"
NUMBER = r"[+-]?(?:\d+(?:\.\d*)?|\.\d+)(?:[eE][+-]?\d+)?[fFdD]?"
FLOAT_ZERO = ("0.0F",) * 3
COMMENT_OR_STRING = re.compile(r'"(?:\\.|[^"\\])*"|//[^\n]*|/\*[\s\S]*?\*/')
MODEL_DECL = r"(?:public )?class (\w+) extends (ModelBase|MowzieModelBase)\s*\{"
RENDERER_DECL = r"(?:public )?class (\w+) extends RenderLiving<(\w+)>\s*\{"
MODEL_FIELDS = r"(?:public |protected |private )?(?:final )?(?:MowzieModelRenderer|ModelRenderer) \w+\s*;"
ROTATION_HELPER = (
    r"(?:public |protected |private )?(?:static )?void (?:setRotateAngle|setRotationAngle|setRotation)"
    r"\((?:ModelRenderer|MowzieModelRenderer) (\w+), float (\w+), float (\w+), float (\w+)\)\s*"
    r"\{\s*\1\.rotateAngleX\s*=\s*\2;\s*\1\.rotateAngleY\s*=\s*\3;\s*\1\.rotateAngleZ\s*=\s*\4;\s*\}"
)


@dataclass
class Cube:
    uv: tuple[int, int]
    values: tuple[str, ...]
    mirror: bool


@dataclass
class Part:
    uv: tuple[int, int] = (0, 0)
    position: tuple[str, ...] = FLOAT_ZERO
    rotation: tuple[str, ...] = FLOAT_ZERO
    mirror: bool = False
    parent: str | None = None
    cubes: list[Cube] = field(default_factory=list)


def uncomment(source):
    return COMMENT_OR_STRING.sub(lambda match: match[0] if match[0].startswith('"') else ' ', source)


def numbers(text, count):
    values = tuple(value.strip() for value in text.split(','))
    if len(values) != count or not all(re.fullmatch(NUMBER, value) for value in values):
        raise ValueError("nonliteral geometry")
    return values


def as_float(value):
    return value.rstrip('fFdD') + 'F'


def geometry(source, name):
    constructor = re.search(r"\b(?:(?:public|protected|private)\s+)?" + name
                            + r"\s*\(\s*\)\s*\{([^{}]*)\}", source)
    if not constructor:
        raise ValueError("unmatched no-argument constructor or nested constructor logic")
    parts = {}
    dimensions = {}
    rotation_calls = False
    statements = constructor[1].split(';')
    for raw in statements:
        statement = raw.strip().replace('this.', '')
        if not statement or statement in {'super()', 'setInitPose()'}:
            continue
        size = re.fullmatch(r"texture(Width|Height)\s*=\s*(\d+)", statement)
        if size:
            dimensions[size[1]] = int(size[2])
            continue
        new = re.fullmatch(
            r"(\w+)\s*=\s*new (?:MowzieModelRenderer|ModelRenderer)\(\s*this"
            r"\s*(?:,\s*(-?\d+)\s*,\s*(-?\d+)\s*)?\)", statement)
        if new:
            if new[1] in parts:
                raise ValueError("duplicate part initialization")
            parts[new[1]] = Part(uv=(int(new[2] or 0), int(new[3] or 0)))
            continue
        call = re.fullmatch(r"(\w+)\.(setRotationPoint|addBox|addChild|setTextureOffset)\((.*)\)", statement, re.S)
        if call and call[1] in parts:
            part = parts[call[1]]
            operation, arguments = call[2], call[3]
            if operation == 'setRotationPoint':
                part.position = numbers(arguments, 3)
            elif operation == 'setTextureOffset':
                part.uv = tuple(int(value) for value in numbers(arguments, 2))
            elif operation == 'addChild':
                child = parts.get(arguments.strip())
                if child is None or child.parent is not None or child is part:
                    raise ValueError("unmatched or repeated child")
                child.parent = call[1]
            else:
                count = arguments.count(',') + 1
                if count not in (6, 7):
                    raise ValueError("unsupported addBox overload")
                values = numbers(arguments, count)
                part.cubes.append(Cube(part.uv, values, part.mirror))
            continue
        angle = re.fullmatch(r"(?:setRotateAngle|setRotationAngle|setRotation)\(\s*(\w+)\s*,(.*)\)", statement, re.S)
        if angle and angle[1] in parts:
            parts[angle[1]].rotation = numbers(angle[2], 3)
            rotation_calls = True
            continue
        box = re.fullmatch(
            r"(\w+)\.cubeList\.add\(new ModelBox\(\1,\s*(-?\d+),\s*(-?\d+),\s*(.*),\s*(true|false)\)\)",
            statement, re.S)
        if box and box[1] in parts:
            parts[box[1]].cubes.append(Cube((int(box[2]), int(box[3])), numbers(box[4], 7), box[5] == 'true'))
            continue
        axis = re.fullmatch(r"(\w+)\.(rotateAngle|rotationPoint)([XYZ])\s*=\s*(" + NUMBER + r")", statement)
        if axis and axis[1] in parts:
            part = parts[axis[1]]
            vector = list(part.rotation if axis[2] == 'rotateAngle' else part.position)
            vector['XYZ'.index(axis[3])] = axis[4]
            if axis[2] == 'rotateAngle':
                part.rotation = tuple(vector)
            else:
                part.position = tuple(vector)
            continue
        flag = re.fullmatch(r"(\w+)\.mirror\s*=\s*(true|false)", statement)
        if flag and flag[1] in parts:
            parts[flag[1]].mirror = flag[2] == 'true'
            continue
        raise ValueError("unsupported constructor statement: " + ' '.join(statement.split())[:96])
    if rotation_calls and not re.search(ROTATION_HELPER, source):
        raise ValueError("unrecognized rotation helper")
    if not parts or dimensions.keys() != {'Width', 'Height'}:
        raise ValueError("missing parts or literal texture dimensions")
    return constructor, parts, dimensions


def simple_animation(source, parts):
    method = re.search(r"(?:public |protected )?void setRotationAngles\(([^()]*)\)\s*\{([^{}]*)\}", source)
    if not method:
        return None
    signature = re.fullmatch(r"float (\w+),\s*" * 6 + r"Entity (\w+)", method[1].strip())
    if not signature:
        return None
    parameters = dict(zip(signature.groups()[:6], ('swing', 'speed', 'age', 'yaw', 'pitch', '0.0625F')))
    names = set(parameters)
    variables = {}
    result = []
    for raw in method[2].split(';'):
        statement = raw.strip().replace('this.', '')
        if not statement:
            continue
        forwarded = re.fullmatch(r"super\.setRotationAngles\(([^()]*)\)", statement)
        if forwarded and tuple(arg.strip() for arg in forwarded[1].split(',')) == signature.groups():
            continue
        assignment = re.fullmatch(r"(\w+)\.(rotateAngle|rotationPoint)([XYZ])\s*=\s*(.+)", statement, re.S)
        declaration = re.fullmatch(r"float (\w+)\s*=\s*(.+)", statement, re.S)
        if assignment and assignment[1] in parts:
            part = assignment[1]
            alias = variables.setdefault(part, f'animatedPart{len(variables)}')
            axis = assignment[3].lower()
            field = axis + 'Rot' if assignment[2] == 'rotateAngle' else axis
            target = f'{alias}.{field}'
            expression = assignment[4]
        elif declaration and declaration[1] not in names and declaration[1] not in parameters.values():
            target = f'float {declaration[1]}'
            expression = declaration[2]
        else:
            return None
        tokens = re.findall(NUMBER + r"|[A-Za-z_]\w*(?:\.[A-Za-z_]\w*)*|[+*/%()\s-]", expression)
        permitted = {'Math.PI', 'Math.toRadians', 'Math.sin', 'Math.cos', 'MathHelper.sin', 'MathHelper.cos', 'float'}
        if ''.join(tokens) != expression or any(
                re.fullmatch(r"[A-Za-z_]\w*(?:\.[A-Za-z_]\w*)*", token)
                and token not in names and token not in permitted for token in tokens):
            return None
        converted = ''.join(parameters.get(token, token.replace('MathHelper.', 'Mth.')) for token in tokens)
        result.append(f'        {target} = {converted};')
        if declaration:
            names.add(declaration[1])
    if not result or not variables:
        return None
    bindings = []
    for part, alias in variables.items():
        tree = [part]
        while (parent := parts[tree[-1]].parent) is not None:
            if parent in tree:
                return None
            tree.append(parent)
        access = 'root' + ''.join(f'.getChild("{key}")' for key in reversed(tree))
        bindings.append(f'        var {alias} = {access};')
    return method[0], bindings + result, set(variables)


def simple_render(source, model, constructor, parts, animation):
    remainder = source[model.end():constructor.start()] + source[constructor.end():]
    remainder = re.sub(ROTATION_HELPER, '', remainder)
    remainder = re.sub(MODEL_FIELDS, '', remainder)
    remainder = re.sub(r'@Override\s*', '', remainder)
    if animation:
        remainder = remainder.replace(animation[0], '', 1)
    render = re.fullmatch(
        r"\s*(?:public |protected )?void render\(([^()]*)\)\s*\{([^{}]+)\}\s*\}\s*", remainder)
    if not render or model[2] == 'MowzieModelBase':
        return None
    signature = re.fullmatch(r"Entity (\w+),\s*" + r"float (\w+),\s*" * 5 + r"float (\w+)", render[1].strip())
    scale = re.search(r"(?:^|,)\s*float (\w+)\s*$", render[1])
    commands = [line.strip() for line in render[2].split(';') if line.strip()]
    roots = []
    for line in commands:
        animate = re.fullmatch(r"(?:this\.)?setRotationAngles\(([^()]*)\)", line)
        if animation and animate and signature and not roots:
            arguments = tuple(arg.strip() for arg in animate[1].split(','))
            if arguments == signature.groups()[1:] + signature.groups()[:1]:
                continue
        call = re.fullmatch(r"(?:this\.)?(\w+)\.render\(\s*(\w+|" + NUMBER + r")\s*\)", line)
        if not call or call[1] not in parts or parts[call[1]].parent is not None:
            return None
        if call[2] != '0.0625F' and (not scale or call[2] != scale[1]):
            return None
        roots.append(call[1])
    if animation:
        for animated in animation[2]:
            while parts[animated].parent is not None:
                animated = parts[animated].parent
            if animated not in roots:
                return None
    return roots if roots and len(roots) == len(set(roots)) else None


def emit_model(package, name, parts, size, roots, animation):
    output = [
        f'package {package};', '',
        'import net.minecraft.client.model.HierarchicalModel;',
        'import net.minecraft.client.model.geom.ModelPart;',
        'import net.minecraft.client.model.geom.PartPose;',
        'import net.minecraft.client.model.geom.builders.CubeDeformation;',
        'import net.minecraft.client.model.geom.builders.CubeListBuilder;',
        'import net.minecraft.client.model.geom.builders.LayerDefinition;',
        'import net.minecraft.client.model.geom.builders.MeshDefinition;',
        'import net.minecraft.util.Mth;',
        'import net.minecraft.world.entity.Entity;', '',
        f'public final class {name}<T extends Entity> extends HierarchicalModel<T> {{',
        '    private final ModelPart root;', '',
        f'    public {name}(ModelPart root) {{', '        this.root = root;', '    }', '',
        '    public static LayerDefinition createLayer() {',
        '        var mesh = new MeshDefinition();', '        var root = mesh.getRoot();',
    ]
    children = {}
    for key, part in parts.items():
        children.setdefault(part.parent, []).append(key)
    variables = {key: f'part{index}' for index, key in enumerate(parts)}
    visited = set()

    def add(key, parent):
        if key in visited:
            raise ValueError("cycle in model parts")
        visited.add(key)
        part = parts[key]
        pose = ', '.join(map(as_float, part.position + part.rotation))
        variable = variables[key]
        prefix = f'var {variable} = ' if key in children else ''
        output.append(f'        {prefix}{parent}.addOrReplaceChild("{key}", CubeListBuilder.create()')
        for cube in part.cubes:
            values = ', '.join(map(as_float, cube.values[:6]))
            if len(cube.values) == 7 and float(cube.values[-1].rstrip('fFdD')) != 0:
                values += f', new CubeDeformation({as_float(cube.values[-1])})'
            mirror = str(cube.mirror).lower()
            output.append(f'                .texOffs({cube.uv[0]}, {cube.uv[1]}).mirror({mirror}).addBox({values})')
        output[-1] += ','
        output.append(f'                PartPose.offsetAndRotation({pose}));')
        for child in children.get(key, []):
            add(child, variable)

    original_roots = children.get(None, [])
    if not original_roots:
        raise ValueError("model has no root parts")
    if roots is None:
        roots = original_roots
    for root in roots:
        add(root, 'root')
    if roots == original_roots and len(visited) != len(parts):
        raise ValueError("disconnected model part hierarchy")
    output += [
        f'        return LayerDefinition.create(mesh, {size["Width"]}, {size["Height"]});',
        '    }', '',
        '    @Override', '    public ModelPart root() {', '        return root;', '    }', '',
        '    @Override',
        '    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {',
    ]
    if animation:
        output.extend(animation[1])
    output.extend(('    }', '}'))
    return '\n'.join(output) + '\n'


def renderer_body(source):
    source = re.sub(r'^(?:package|import) .*?;\s*', '', source, flags=re.M)
    return re.sub(r'@(?:Override|SideOnly\(Side\.CLIENT\))\s*', '', source).strip()


def renderer_adapter(source, package):
    body = renderer_body(source)
    empty = re.fullmatch(
        r'public class (\w+)(?:<T extends Entity>)? extends Render<(\w+)>\s*\{'
        r'\s*public \1\(RenderManager (\w+)\)\s*\{\s*super\(\3\);\s*\}'
        r'\s*protected ResourceLocation getEntityTexture\(\2 \w+\)\s*\{\s*return null;\s*\}\s*\}', body)
    if empty:
        name = empty[1]
        return f'''package {package};

import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

public final class {name}<T extends Entity> extends EntityRenderer<T> {{
    public {name}(EntityRendererProvider.Context context) {{
        super(context);
    }}

    @Override
    public ResourceLocation getTextureLocation(T entity) {{
        return MissingTextureAtlasSprite.getLocation();
    }}
}}
'''
    item = re.fullmatch(
        r'public class (\w+) extends RenderSnowball<\w+>\s*\{'
        r'\s*public \1\(RenderManager (\w+)(?:,\s*RenderItem (\w+))?\)\s*\{'
        r'\s*super\(\2,\s*ItemRegistry\.(\w+),\s*(?:\3|Minecraft.getMinecraft\(\).getRenderItem\(\))\);\s*\}\s*\}',
        body)
    if item:
        name = item[1]
        return f'''package {package};

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ItemSupplier;

// The entity's ItemSupplier must return the port of ItemRegistry.{item[4]}.
public final class {name}<T extends Entity & ItemSupplier> extends ThrownItemRenderer<T> {{
    public {name}(EntityRendererProvider.Context context) {{
        super(context);
    }}
}}
'''
    return None


def renderer_match(source):
    imports = re.findall(r'import (' + re.escape(BASE) + r'\.model[.\w]+);', source)
    body = renderer_body(source)
    declaration = re.match(RENDERER_DECL, body)
    if not declaration:
        raise ValueError("custom or unsupported renderer base")
    name, entity = declaration.groups()
    texture_method = (
        r'protected ResourceLocation getEntityTexture\(' + entity + r' \w+\)\s*'
        r'\{\s*return (\w+);\s*\}')
    field = re.search(texture_method, body)
    if not field:
        raise ValueError("custom texture lookup")
    texture_field = (
        r'(?:(?:public|private|protected|static|final)\s+)*ResourceLocation ' + field[1] + r'\s*='
        r'\s*new ResourceLocation\(\s*(?:(?:ModInfo\.ID|"thebetweenlands")\s*,\s*"([a-z0-9/._-]+)"'
        r'|"thebetweenlands:([a-z0-9/._-]+)"|ModInfo\.ID\s*\+\s*":([a-z0-9/._-]+)")\s*\);')
    texture = re.search(texture_field, body)
    base_call = r'super\(\w+,\s*new (\w+)\(\),\s*(' + NUMBER + r')\);'
    constructors = list(re.finditer(base_call, body))
    if not texture or len(constructors) != 1:
        raise ValueError("unmatched texture constant or renderer constructor")
    model, shadow = constructors[0].groups()
    models = [model_import for model_import in imports if model_import.endswith('.' + model)]
    if len(models) != 1:
        raise ValueError("unresolved model import")
    simple_constructor = (r'public ' + name + r'\(RenderManager \w+\)\s*'
                          r'\{\s*' + base_call + r'\s*\}')
    simple = re.fullmatch(
        RENDERER_DECL + r'\s*' + texture_field + r'\s*' + simple_constructor
        + r'\s*' + texture_method + r'\s*\}', body)
    return name, entity, next(value for value in texture.groups() if value), shadow, models[0], bool(simple)


def emit_renderer(package, name, texture, shadow, model):
    short_model = model.rsplit('.', 1)[1]
    return f'''package {package};

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;
import {model};

public final class {name}<T extends Mob> extends MobRenderer<T, {short_model}<T>> {{
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("thebetweenlands", "{texture}");

    public {name}(EntityRendererProvider.Context context) {{
        super(context, new {short_model}<>({short_model}.createLayer().bakeRoot()), {as_float(shadow)});
    }}

    @Override
    public ResourceLocation getTextureLocation(T entity) {{
        return TEXTURE;
    }}
}}
'''


def write_candidate(output, relative, content, status):
    target = output / 'java' / BASE.replace('.', '/') / relative
    target.parent.mkdir(parents=True, exist_ok=True)
    note = ('// Generated candidate. Verify visual parity before registering or integrating.\n'
            if status in {'static_candidate', 'animated_candidate', 'adapter_candidate'} else
            '// Geometry/rendering draft. Legacy animation or render behavior still needs a manual port.\n')
    target.write_text(note + content, encoding='utf-8')


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('legacy_render', type=Path)
    parser.add_argument('output', type=Path, help='A fresh output directory outside the Java source sets')
    args = parser.parse_args()
    if not all((args.legacy_render / name).is_dir() for name in ('entity', 'model')):
        parser.error('legacy_render must contain the entity and model packages')
    project = Path(__file__).resolve().parents[1]
    output = args.output.resolve()
    if not output.is_relative_to(project / 'build'):
        parser.error('output must be a fresh directory under the modern project build directory')
    output.mkdir(parents=True, exist_ok=False)
    modern_render = project / 'common/src/main/java' / BASE.replace('.', '/')
    assets = project / 'common/src/main/resources/assets/thebetweenlands'
    models = {}
    report = []
    for family in ('model', 'entity'):
        for path in sorted((args.legacy_render / family).rglob('*.java')):
            relative = path.relative_to(args.legacy_render)
            entry = {'file': relative.as_posix()}
            report.append(entry)
            if (modern_render / relative).is_file():
                entry['status'] = 'existing_port'
                continue
            source = uncomment(path.read_text(encoding='utf-8'))
            package = BASE + '.' + '.'.join(relative.parent.parts)
            try:
                if family == 'model':
                    model = re.search(MODEL_DECL, source)
                    if not model or model[1] != path.stem:
                        raise ValueError('custom model base, JSON loader, baked model or shared helper')
                    if re.search(r'\bclass\s+\w+', source[model.end():]):
                        raise ValueError('nested model class')
                    constructor, parts, size = geometry(source, model[1])
                    animation = simple_animation(source, parts)
                    roots = simple_render(source, model, constructor, parts, animation)
                    code = emit_model(package, model[1], parts, size, roots, animation if roots else None)
                    status = ('animated_candidate' if animation else 'static_candidate') if roots else 'geometry_draft'
                    models[package + '.' + model[1]] = status
                else:
                    code = renderer_adapter(source, package)
                    if code:
                        status = 'adapter_candidate'
                    else:
                        name, entity, texture, shadow, model, simple = renderer_match(source)
                        entry.update(legacy_entity=entity, model=model, texture=texture)
                        if model not in models:
                            raise ValueError('legacy model has no generated candidate: ' + model)
                        if not (assets / texture).is_file():
                            raise ValueError('missing modern texture: ' + texture)
                        code = emit_renderer(package, name, texture, shadow, model)
                        status = models[model] if simple else 'geometry_draft'
                        if not simple:
                            entry['reason'] = 'base renderer only; custom methods or layers require a manual port'
                write_candidate(output, relative, code, status)
                entry['status'] = status
            except ValueError as error:
                entry.update(status='manual', reason=str(error))
            if entry['status'] in {'manual', 'geometry_draft'}:
                markers = {
                    'legacy render state': r'\b(?:GlStateManager|GL11)\b',
                    'custom vertex submission': r'\b(?:BufferBuilder|Tessellator)\b',
                    'render layers': r'\b(?:LayerRenderer|addLayer)\b',
                    'animation': r'\b(?:setLivingAnimations|setRotationAngles|MowzieModelBase)\b',
                    'legacy model loaders or baking': r'\b(?:IModel|IBakedModel|ModelLoaderRegistry|IModelState)\b',
                }
                entry['patterns'] = [label for label, pattern in markers.items() if re.search(pattern, source)]
    (output / 'report.json').write_text(json.dumps(report, indent=2) + '\n', encoding='utf-8')
    for family in ('model', 'entity'):
        entries = [entry for entry in report if entry['file'].startswith(family + '/')]
        counts = {status: sum(entry['status'] == status for entry in entries)
                  for status in ('existing_port', 'static_candidate', 'animated_candidate', 'adapter_candidate', 'geometry_draft', 'manual')}
        print(f'{family}: {len(entries)} files, ' + ', '.join(f'{count} {status}' for status, count in counts.items()))


if __name__ == '__main__':
    main()
