#!/usr/bin/env python3
"""Convert Betweenlands 1.12.2 blockstates to Minecraft 1.21.1 asset JSON."""

import argparse
from itertools import combinations, product
import json
from pathlib import Path
import re
import sys

from convert_models import ManualPort, matches_output, model_location, texture_location


MODEL_RENAMES = {
    "fence_gate_closed": "template_fence_gate",
    "fence_gate_open": "template_fence_gate_open",
    "wall_gate_closed": "template_fence_gate_wall",
    "wall_gate_open": "template_fence_gate_wall_open",
    "glass_pane_post": "template_glass_pane_post",
    "glass_pane_side": "template_glass_pane_side",
    "glass_pane_side_alt": "template_glass_pane_side_alt",
    "glass_pane_noside": "template_glass_pane_noside",
    "glass_pane_noside_alt": "template_glass_pane_noside_alt",
    "normal_torch": "template_torch",
    "normal_torch_wall": "template_torch_wall",
    "lever_off": "lever_on",
    "snow": "snow_block",
}
DOOR_MODELS = {"door_bottom", "door_bottom_rh", "door_top", "door_top_rh"}
CHOICE_FIELDS = {"model", "x", "y", "uvlock", "weight"}
PROPERTY = re.compile(r"[a-z0-9_]+")
NAMESPACE = "thebetweenlands"


def state_conditions(key: str) -> dict:
    if key in {"", "normal"}:
        return {}
    conditions = {}
    for clause in key.split(","):
        name, _, value = clause.partition("=")
        if not PROPERTY.fullmatch(name) or not PROPERTY.fullmatch(value) or name in conditions:
            raise ManualPort(f"unsupported state key {key!r}")
        conditions[name] = value
    return dict(sorted(conditions.items()))


def state_key(conditions: dict) -> str:
    return ",".join(f"{name}={value}" for name, value in conditions.items())


def model_reference(location: str, conditions: dict) -> str:
    namespace, separator, path = location.partition(":")
    if not separator:
        namespace, path = "minecraft", namespace
    if path.startswith(("block/", "blocks/")):
        path = path.split("/", 1)[1]
    if namespace == "forge" or path.startswith("internal/") or "#" in path:
        raise ManualPort(f"legacy model loader reference {location!r}")
    if namespace == "minecraft":
        if path in DOOR_MODELS:
            hinge, opened = conditions.get("hinge"), conditions.get("open")
            if hinge not in {"left", "right"} or opened not in {"false", "true"}:
                raise ManualPort(f"door model {location!r} needs hinge and open states")
            path = f"{path.removesuffix('_rh')}_{hinge}" + ("_open" if opened == "true" else "")
        path = MODEL_RENAMES.get(path, path)
    return model_location(f"{namespace}:block/{path}")


def merge_variant(base: dict, override: dict) -> dict:
    merged = base | override
    # Forge treats x and y as a single rotation, with the absent axis defaulting to zero.
    if {"x", "y", "transform"} & override.keys():
        for field in {"x", "y", "transform"} - override.keys():
            merged.pop(field, None)
    for field in {"textures", "submodel"}:
        if field in base and field in override:
            merged[field] = base[field] | override[field]
    return merged


def forge_variant(data: dict, key: str) -> dict:
    data = {name: value for name, value in data.items() if name != "__comment"}
    parts = data.get("submodel")
    if isinstance(parts, str):
        # A shorthand submodel takes the entire variant's settings under its own state key.
        if not key:
            raise ManualPort("shorthand submodel in defaults")
        part = {name: value for name, value in data.items() if name != "submodel"}
        return {"submodel": {key: (part | {"model": parts}, True)}}
    if "submodel" in data and not isinstance(parts, dict):
        raise ManualPort("unsupported submodel definition")
    if parts:
        data["submodel"] = {name: (part, False) for name, part in parts.items()}
    return data


def expand_variants(variants: dict, defaults: dict) -> dict:
    properties = {}
    explicit = {}
    for key, value in variants.items():
        if key in {"inventory", "__comment"}:
            continue
        if isinstance(value, dict) and isinstance(next(iter(value.values()), None), dict):
            properties[key] = {
                name: forge_variant(variant, f"{key}={name}")
                for name, variant in value.items() if name != "__comment"
            }
        else:
            choices = value if isinstance(value, list) else [value]
            explicit[key] = [forge_variant(choice, key) for choice in choices]

    expanded = {}
    names = sorted(properties)
    if names:
        for values in product(*(properties[name] for name in names)):
            conditions = dict(zip(names, values))
            merged = {}
            # Forge gives earlier property names precedence when fields overlap.
            for name, value in reversed(list(conditions.items())):
                merged = merge_variant(merged, properties[name][value])
            expanded[state_key(conditions)] = [merged]
    for key, choices in explicit.items():
        expanded[key] = [merge_variant(expanded.get(key, [{}])[0], choice) for choice in choices]
    return {
        key: [merge_variant(defaults, choice) for choice in choices]
        for key, choices in expanded.items()
    }


def convert_choice(choice: dict, conditions: dict, generated: dict, model_dir: Path) -> dict:
    extra = choice.keys() - CHOICE_FIELDS - {"textures"}
    if extra:
        raise ManualPort(f"Forge fields {', '.join(sorted(extra))}")
    if not choice.get("model"):
        raise ManualPort("state has no base model")
    reference = model_reference(choice["model"], conditions)
    textures = choice.get("textures", {})
    if textures:
        converted_textures = {}
        for name, texture in textures.items():
            if not isinstance(texture, str) or not texture:
                raise ManualPort(f"unsupported texture override {name!r}")
            if texture.startswith("#") and texture[1:] not in textures:
                raise ManualPort(f"unresolved texture override {texture!r}")
            converted_textures[name] = texture_location(texture)
        model = {"parent": reference, "textures": converted_textures}
        signature = json.dumps(model, sort_keys=True)
        if signature not in generated:
            generated[signature] = (model_dir / f"{len(generated)}.json", model)
        path, _ = generated[signature]
        reference = model_location(f"{NAMESPACE}:{path.with_suffix('').as_posix()}")

    result = {"model": reference}
    for axis in ("x", "y"):
        if axis in choice:
            angle = choice[axis]
            if type(angle) is not int or angle % 90:
                raise ManualPort(f"unsupported {axis} rotation {angle!r}")
            result[axis] = angle % 360
    if "uvlock" in choice:
        uvlock = choice["uvlock"]
        if uvlock in ("true", "false"):
            uvlock = uvlock == "true"
        if type(uvlock) is not bool:
            raise ValueError("uvlock must be a boolean")
        result["uvlock"] = uvlock
    if "weight" in choice:
        if type(choice["weight"]) is not int or choice["weight"] < 1:
            raise ValueError("weight must be a positive integer")
        result["weight"] = choice["weight"]
    return result


def convert_blockstate(data: dict, relative_path: Path) -> tuple[dict, dict]:
    if "forge_marker" in data:
        if data["forge_marker"] != 1 or data.keys() - {"forge_marker", "defaults", "variants", "__comment"}:
            raise ManualPort("unsupported Forge blockstate format")
        defaults = forge_variant(data.get("defaults", {}), "")
        variants = expand_variants(data["variants"], defaults)
    else:
        if data.keys() - {"variants", "multipart", "__comment"}:
            raise ManualPort("unsupported blockstate fields")
        variants = {
            key: value if isinstance(value, list) else [value]
            for key, value in data.get("variants", {}).items() if key not in {"inventory", "__comment"}
        }

    generated = {}
    model_dir = Path("block/converted_blockstates") / relative_path.with_suffix("")
    states = [(state_conditions(key), choices) for key, choices in variants.items()]
    # Partial selectors are valid in 1.21.1 only if they match disjoint states.
    for (first, _), (second, _) in combinations(states, 2):
        if not any(first[name] != second[name] for name in first.keys() & second.keys()):
            raise ManualPort(f"overlapping state selectors {state_key(first)!r} and {state_key(second)!r}")

    def convert_choices(choices, conditions):
        if not choices:
            raise ValueError("a model choice list cannot be empty")
        converted = [convert_choice(choice, conditions, generated, model_dir) for choice in choices]
        return converted[0] if len(converted) == 1 else converted

    result = {}
    if any(choice.get("submodel") for _, choices in states for choice in choices):
        multipart = []
        for conditions, choices in states:
            if not any(choice.get("submodel") for choice in choices):
                parts = [convert_choices(choices, conditions)]
            else:
                if len(choices) != 1:
                    raise ManualPort("combined model with weighted base choices")
                base = choices[0].copy()
                submodels = base.pop("submodel")
                converted_base = convert_choices([base], conditions)
                if converted_base.get("x", 0) or converted_base.get("y", 0):
                    raise ManualPort("combined model with a rotated base")
                parts = [converted_base]
                for name in sorted(submodels):
                    submodel, shorthand = submodels[name]
                    if submodel is None:
                        continue
                    if isinstance(submodel, list):
                        if len(submodel) != 1:
                            raise ManualPort("combined model with randomized submodels")
                        submodel = submodel[0]
                    inherited = {"textures": base.get("textures", {})}
                    if shorthand and "defaults" in data and "uvlock" in base:
                        inherited["uvlock"] = base["uvlock"]
                    part = merge_variant(inherited, submodel)
                    parts.append(convert_choices([part], conditions))
            for part in parts:
                multipart.append(({"when": conditions} if conditions else {}) | {"apply": part})
        result["multipart"] = multipart
    elif states:
        result["variants"] = {
            state_key(conditions): convert_choices(choices, conditions) for conditions, choices in states
        }

    for part in data.get("multipart", []):
        if part.keys() - {"when", "apply"}:
            raise ManualPort("unsupported multipart fields")
        apply = part["apply"]
        result.setdefault("multipart", []).append(
            part | {"apply": convert_choices(apply if isinstance(apply, list) else [apply], {})}
        )
    if not result:
        raise ManualPort("no world blockstates")
    return result, dict(generated.values())


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("source", type=Path, help="legacy blockstates directory")
    parser.add_argument("destination", type=Path, help="output namespace root for blockstates/ and models/")
    parser.add_argument("--check", action="store_true", help="exit 1 if convertible output would change")
    args = parser.parse_args()

    source = args.source.resolve()
    destination = args.destination.resolve()
    legacy = Path(__file__).resolve().parents[2] / "The-Betweenlands"
    if (destination.is_relative_to(source) or source.is_relative_to(destination)
            or destination.is_relative_to(legacy)):
        parser.error("destination must be separate from the source and outside the legacy tree")

    files = sorted(path for path in source.rglob("*.json") if path.is_file())
    if not files:
        parser.error(f"no blockstate JSON files found in {source}")

    updates = {}
    skipped = 0
    inventories = 0
    for path in files:
        relative_path = path.relative_to(source)
        try:
            original = json.loads(path.read_text(encoding="utf-8"))
            blockstate, models = convert_blockstate(original, relative_path)
            outputs = {Path("blockstates") / relative_path: blockstate}
            outputs.update({Path("models") / name: model for name, model in models.items()})
            for relative_output, output in outputs.items():
                target = destination / relative_output
                if target.resolve() != target:
                    raise ValueError(f"output path follows a symbolic link: {target}")
                if not matches_output(target, output):
                    updates[target] = output
        except ManualPort as error:
            print(f"{relative_path}: manual port required ({error})", file=sys.stderr)
            skipped += 1
            continue
        except (OSError, ValueError, AttributeError, KeyError, TypeError) as error:
            parser.error(f"{relative_path}: {error}")
        if "inventory" in original.get("variants", {}):
            inventories += 1

    if not args.check:
        for path, output in updates.items():
            path.parent.mkdir(parents=True, exist_ok=True)
            path.write_text(json.dumps(output, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")

    action = "would update" if args.check else "updated"
    print(
        f"{len(files) - skipped} blockstates convertible, {action} {len(updates)} JSON files, "
        f"{skipped} blockstates need a manual port, {inventories} converted files have inventory variants to port"
    )
    raise SystemExit(int(args.check and bool(updates)))


if __name__ == "__main__":
    main()
