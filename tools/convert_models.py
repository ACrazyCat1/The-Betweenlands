#!/usr/bin/env python3
"""Convert Betweenlands 1.12.2 block and item model JSON to Minecraft 1.21.1."""

import argparse
import json
import re
import sys
from pathlib import Path

from convert_block_models import VANILLA_PARENTS, VANILLA_TEXTURES, convert_location


MODEL_RENAMES = VANILLA_PARENTS | {
    "block/fence_gate_closed": "block/template_fence_gate",
}
TEXTURE_RENAMES = VANILLA_TEXTURES | {
    "item/fish_cod_raw": "item/cod",
}
RESOURCE_LOCATION = re.compile(r"[a-z0-9_.-]+:[a-z0-9_/.-]+")


class ManualPort(ValueError):
    """The model needs a rendering or asset decision."""


def model_location(location: str) -> str:
    converted = convert_location(location, MODEL_RENAMES)
    if not RESOURCE_LOCATION.fullmatch(converted):
        raise ManualPort(f"legacy model reference {location!r}")
    return converted


def texture_location(location: str) -> str:
    if location.startswith("#"):
        return location
    namespace, separator, path = location.rpartition(":")
    if path.startswith("items/"):
        location = namespace + separator + "item/" + path.removeprefix("items/")
    converted = convert_location(location, TEXTURE_RENAMES)
    if converted == "minecraft:item_frame":
        raise ManualPort("ambiguous legacy texture 'item_frame'")
    if not RESOURCE_LOCATION.fullmatch(converted):
        raise ManualPort(f"legacy texture reference {location!r}")
    return converted


def read_model(source: str, relative_path: Path) -> dict:
    try:
        model = json.loads(source)
    except json.JSONDecodeError:
        if relative_path != Path("item/weedwood_fishing_rod.json"):
            raise
        # The legacy rod has one stray closing brace after its complete object.
        stripped = source.lstrip()
        model, end = json.JSONDecoder().raw_decode(stripped)
        if stripped[end:].strip() != "}":
            raise
    if not isinstance(model, dict):
        raise ValueError("expected a JSON object")
    return model


def convert_model(model: dict) -> None:
    if {"variants", "multipart", "loader"}.intersection(model):
        raise ManualPort("custom loader or blockstate data")
    if "forge_marker" in model:
        # The simple Forge models in this pack use ordinary JSON model fields.
        if model["forge_marker"] != 1 or model.keys() - {
            "forge_marker", "parent", "textures", "display",
        } or "parent" not in model:
            raise ManualPort("Forge model outside the simple parent-based format")
        del model["forge_marker"]
    if "parent" in model:
        model["parent"] = model_location(model["parent"])

    textures = model.get("textures", {})
    for key, texture in textures.items():
        textures[key] = texture_location(texture)

    for element in model.get("elements", []):
        for face in element["faces"].values():
            face["texture"] = texture_location(face["texture"])

    for override in model.get("overrides", []):
        override["model"] = model_location(override["model"])


def matches_output(path: Path, model: dict) -> bool:
    try:
        current = json.loads(path.read_text(encoding="utf-8"))
    except (FileNotFoundError, ValueError):
        return False
    return json.dumps(current, sort_keys=True) == json.dumps(model, sort_keys=True)


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("source", type=Path, help="legacy models directory containing block/ and item/")
    parser.add_argument("destination", type=Path, help="separate output models directory")
    parser.add_argument("--check", action="store_true", help="exit 1 if convertible output would change")
    args = parser.parse_args()

    source = args.source.resolve()
    destination = args.destination.resolve()
    if destination.is_relative_to(source) or source.is_relative_to(destination):
        parser.error("source and destination must be separate directories")

    files = sorted(
        path for kind in ("block", "item") for path in (source / kind).rglob("*")
        if path.is_file() and path.suffix in {".json", ".mlmeta"}
    )
    if not files:
        parser.error(f"no block or item models found in {source}")

    updates = {}
    skipped = 0
    renderer_count = 0
    for path in files:
        relative_path = path.relative_to(source)
        target = destination / relative_path
        try:
            if path.suffix == ".mlmeta":
                raise ManualPort("legacy custom loader metadata")
            model = read_model(path.read_text(encoding="utf-8"), relative_path)
            convert_model(model)
            if target.resolve() != target:
                raise ValueError(f"output path follows a symbolic link: {target}")
            if not matches_output(target, model):
                updates[target] = model
        except ManualPort as error:
            print(f"{relative_path}: manual port required ({error})", file=sys.stderr)
            skipped += 1
            continue
        except (OSError, ValueError, AttributeError, KeyError, TypeError) as error:
            parser.error(f"{relative_path}: {error}")
        if model.get("parent") == "minecraft:builtin/entity":
            print(f"{relative_path}: requires a registered item renderer", file=sys.stderr)
            renderer_count += 1

    if not args.check:
        for path, model in updates.items():
            path.parent.mkdir(parents=True, exist_ok=True)
            path.write_text(json.dumps(model, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")

    action = "would update" if args.check else "updated"
    print(
        f"{len(files) - skipped} models convertible, {action} {len(updates)}, "
        f"{skipped} files require a manual port, {renderer_count} converted models need renderers"
    )
    raise SystemExit(int(args.check and bool(updates)))


if __name__ == "__main__":
    main()
