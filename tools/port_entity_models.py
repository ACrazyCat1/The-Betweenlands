"""Regenerate the shared entity layers from the supplied 1.12 sources."""
from pathlib import Path
import re

import convert_entity_rendering as legacy

SOURCE = Path('../The-Betweenlands/src/main/java/thebetweenlands/client/render/model')
PACKAGE = 'thebetweenlands.client.render.model.entity'
DEST = Path('common/src/main/java') / PACKAGE.replace('.', '/')
EXISTING = {'ModelGecko', 'ModelSwampHag'}
HELPERS = {'ModelBlank', 'ModelBoxCustomizable', 'RenderPendulum', 'ModelBipedLimb'}
PLAYER = {'ModeBipedVolarkite', 'ModelPlayerVolarkite', 'ModelPlayerColored',
          'ModelPlayerRower', 'ModelBipedRower'}


def normalize(path):
    source = legacy.uncomment(path.read_text())
    # Animation groups only reference parts already attached in the constructor.
    source = re.sub(r'\w+\s*=\s*new (?:Mowzie)?ModelRenderer\[\]\s*\{[^{}]*};', '', source)
    source = re.sub(r'new (?:Advanced|Stalactites|Heart)ModelRenderer\(', 'new ModelRenderer(', source)
    source = re.sub(r'ModelRenderer (\w+ = new ModelRenderer)', r'\1', source)
    match path.stem:
        case 'ModelSpiritTreeFaceMaskSmall' | 'ModelSpiritTreeFaceMaskLarge':
            source = source.replace('(boolean isAttachment)', '()').replace('this.isAttachment = isAttachment;', '')
            source = re.sub(r'this.bipedHead.addChild\([^;]+;', '', source)
        case 'ModelLurker':
            source = source.replace('-0.2F + MathUtils.PI', '2.9415927')
            for local in ('tooth', 'tailFin'):
                groups = re.split(r'(?=\b' + local + r' = new ModelRenderer)', source)
                source = ''.join(re.sub(r'\b' + local + r'\b', local + str(i), group)
                                 for i, group in enumerate(groups))
            source = re.sub(r'restingTailRotationAngleXs = new float.*?\}', '', source, flags=re.S)
        case 'ModelDragonFly' | 'ModelWeedwoodRowboat':
            source = source.replace('90 * MathUtils.DEG_TO_RAD', '1.5707964')
            source = source.replace('oars = ShipSide.newEnumMap(ModelRenderer.class, oarLoomLeft, oarLoomRight);', '')
            source = re.sub(r'\w+\.setRotationOrder\(RotationOrder.ZXY\);|boxList.clear\(\);', '', source)
            source = source.replace('init();', re.search(r'void init\(\)\s*\{([^{}]*)}', source)[1])
            source = re.sub(r'add3DTexture\(0, 0, 1F / 32, 4, (\d+)\)', r'addBox(0, 0, 0.03125, 4, \1, 0)', source)
        case 'ModelCryptCrawler':
            source = re.sub(r'\[(\d)\]', r'_\1', source)

        case 'ModelGreeblingCoracle':
            source = re.sub(r'body_base\.\w+ -= [^;]+;', '', source)
        case 'ModelWallHole':
            source = source.replace('boolean blockTextured)', ')').replace('blockTextured ? 16 : 64', '64')
            source = source.replace('this.createModelRenderer(', 'new ModelRenderer(')
            source = re.sub(r', (true|false), blockTextured\)', ')', source)
            source = source.replace('this.window.showModel = false;', '')
    return source


def convert(path):
    source = normalize(path)
    name = path.stem
    _, parts, size = legacy.geometry(source, name)
    if name == 'ModelGreeblingCoracle':
        base = parts['body_base']
        base.position = ('-3.3', '-3.8', '-0.8')
        base.rotation = (base.rotation[0], '-0.78539816', base.rotation[2])

    animation = legacy.simple_animation(source, parts)
    output = legacy.emit_model(PACKAGE, name, parts, size, None, animation)
    if name == 'ModelDragonFly':
        # Use only the front UV rectangle of the legacy sprite. The preview draws both sides.
        output = output.replace('import net.minecraft.client.model.HierarchicalModel;',
                                'import java.util.Set;\nimport net.minecraft.client.model.HierarchicalModel;')
        output = output.replace('import net.minecraft.world.entity.Entity;',
                                'import net.minecraft.core.Direction;\nimport net.minecraft.world.entity.Entity;')
        output = re.sub(r'addBox\(0F, 0F, 0.03125F, 4F, (\d+)F, 0F\)',
                        r'addBox(0F, 0F, 0.5F, 4F, \1F, 0F, Set.of(Direction.NORTH))', output)
    for symbol, package in [('Mth', 'util'), ('CubeDeformation', 'client.model.geom.builders')]:
        if output.count(symbol) == 1:
            output = output.replace(f'import net.minecraft.{package}.{symbol};\n', '')
    expected = len(re.findall(r'\.addBox\(|new ModelBox\(|\.add3DTexture\(', legacy.uncomment(path.read_text())))
    if output.count('.addBox(') != expected:
        raise ValueError(f'{name} lost cuboids during conversion')
    return output

if __name__ == '__main__':
    paths = sorted((SOURCE / 'entity').rglob('*.java'))
    paths += [SOURCE / 'baked/modelbase/shields/ModelLurkerSkinShield.java']
    paths += sorted((SOURCE / 'armor').glob('ModelSpiritTreeFaceMask*.java'))
    models = {path.name: convert(path) for path in paths if path.stem not in EXISTING | HELPERS | PLAYER}
    for name, java in models.items():
        (DEST / name).write_text(java)
    print(f'Converted {len(models)} layers with {sum(java.count(".addBox(") for java in models.values())} cuboids')
