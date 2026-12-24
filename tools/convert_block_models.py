#!/usr/bin/env python3
"""Update block model resource locations for Minecraft 1.21.1."""

import argparse
import json
import re
from pathlib import Path


VANILLA_PARENTS = {
    "block/grass": "block/grass_block",
    "block/torch": "block/template_torch",
    "block/torch_wall": "block/template_torch_wall",
}
VANILLA_TEXTURES = {
    "block/fire_layer_0": "block/fire_0",
    "block/fire_layer_1": "block/fire_1",
}

# Retain the original formatting, including inline faces and vectors.
STRING = r'"(?:[^"\\]|\\.)*"'
PARENT = re.compile(rf'("parent"\s*:\s*)({STRING})')
TEXTURE = re.compile(rf'("texture"\s*:\s*)({STRING})')
TEXTURE_MAP = re.compile(rf'("textures"\s*:\s*\{{)((?:{STRING}|[^"{{}}])*)(\}})')
TEXTURE_ENTRY = re.compile(rf'({STRING}\s*:\s*)({STRING})')


def convert_location(location: str, vanilla_renames: dict[str, str]) -> str:
    if location.startswith("#"):
        return location

    namespace, separator, path = location.partition(":")
    if not separator:
        namespace, path = "minecraft", namespace
    if path.startswith("blocks/"):
        path = "block/" + path.removeprefix("blocks/")
    if namespace == "minecraft":
        path = vanilla_renames.get(path, path)
    return f"{namespace}:{path}"


def replace_location(match: re.Match[str], vanilla_renames: dict[str, str]) -> str:
    original = json.loads(match[2])
    converted = convert_location(original, vanilla_renames)
    if converted == original:
        return match[0]
    return match[1] + json.dumps(converted)


def convert_model(source: str) -> str:
    source = PARENT.sub(lambda match: replace_location(match, VANILLA_PARENTS), source)
    source = TEXTURE.sub(lambda match: replace_location(match, VANILLA_TEXTURES), source)
    return TEXTURE_MAP.sub(
        lambda match: match[1] + TEXTURE_ENTRY.sub(
            lambda entry: replace_location(entry, VANILLA_TEXTURES), match[2]
        ) + match[3],
        source,
    )


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("models", type=Path, help="path to the mod's models directory")
    parser.add_argument("--check", action="store_true", help="report pending changes without writing")
    args = parser.parse_args()

    files = sorted((args.models / "block").rglob("*.json"))
    if not files:
        parser.error(f"no block models found in {args.models / 'block'}")

    updates = {}
    for path in files:
        with path.open(encoding="utf-8", newline="") as model_file:
            source = model_file.read()
        try:
            json.loads(source)
            converted = convert_model(source)
            json.loads(converted)
        except ValueError as error:
            parser.error(f"{path}: {error}")
        if converted != source:
            updates[path] = converted

    if args.check:
        print(f"{len(updates)} of {len(files)} block models need conversion")
        raise SystemExit(bool(updates))

    for path, converted in updates.items():
        path.write_text(converted, encoding="utf-8", newline="")
    print(f"Updated {len(updates)} of {len(files)} block models")


if __name__ == "__main__":
    main()
