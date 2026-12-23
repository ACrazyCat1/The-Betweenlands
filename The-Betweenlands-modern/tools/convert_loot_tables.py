"""Convert the supplied 1.12 loot tables without touching modern block drops."""

import argparse
import json
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT.parent / "The-Betweenlands/src/main/resources/assets/thebetweenlands/loot_tables"
TARGET = ROOT / "common/src/main/resources/data/thebetweenlands/loot_table"
MOD = "thebetweenlands:"


def number(value):
    if isinstance(value, dict):
        return {"type": "minecraft:uniform", **value}
    return value


def condition(old):
    kind = old["condition"]
    if kind == "killed_by_player":
        term = {"condition": "minecraft:killed_by_player"}
        return {"condition": "minecraft:inverted", "term": term} if old.get("inverse") else term
    if kind == MOD + "or":
        return {"condition": "minecraft:any_of", "terms": [condition(c) for c in old["conditions"]]}
    if kind in (MOD + "shared_pool", MOD + "from_shared_pool"):
        return old
    if kind != "entity_properties":
        raise ValueError(old)
    (key, value), = old["properties"].items()
    if key == "on_fire":
        return {"condition": "minecraft:entity_properties", "entity": "this",
                "predicate": {"flags": {"is_on_fire": value}}}
    if key == MOD + "has_item":
        assert old["entity"] == "killer" and value["item"]["id"] == MOD + "swamp_talisman"
        return {"condition": MOD + "has_talisman_piece", "piece": value["item"]["meta"],
                "present": value["has_item"]}
    assert old["entity"] == "this"
    if key == MOD + "is_event_active":
        return {"condition": MOD + "event_active", "event": value["event"]}
    if key == MOD + "loot_modifier":
        return {"condition": MOD + "loot_modifier", **value}
    if value in ("true", "false"):
        value = value == "true"
    return {"condition": MOD + "entity_property", "property": key.removeprefix(MOD), "value": int(value)}


def functions(old, item):
    kind = old["function"]
    if kind == "set_data":
        data = old["data"]
        if isinstance(data, dict):
            return [{"function": MOD + "set_meta_from_array",
                     "data": list(range(data["min"], data["max"] + 1))}]
        if data == 0 or (item == MOD + "slimy_bone" and data == 14):
            return []
        return [{"function": "minecraft:set_components", "components": {"minecraft:custom_model_data": data}}]
    if kind == "set_nbt":
        return [{"function": "minecraft:set_custom_data", "tag": old["tag"]}]
    if kind == "looting_enchant":
        return [{"function": "minecraft:enchanted_count_increase", "enchantment": "minecraft:looting",
                 "count": number(old["count"])}]
    if kind == "furnace_smelt":
        # These three raw foods have no modern smelting recipes yet.
        assert item.endswith("_raw")
        return [{"function": "minecraft:set_item", "item": item[:-4] + "_cooked",
                 "conditions": [condition(c) for c in old["conditions"]]}]
    if kind in ("set_count", "set_damage"):
        field = kind.removeprefix("set_")
        return [{"function": "minecraft:" + kind, field: number(old[field])}]
    if kind in (MOD + "set_meta_from_array", MOD + "set_count_from_anadia", MOD + "set_anadia_properties"):
        return [old]
    raise ValueError(old)


def entry(old):
    kind = old["type"]
    result = {"type": "minecraft:" + kind}
    item = old.get("name")
    if kind == "item":
        if item == MOD + "items_misc" and any(f.get("data") == 14 for f in old.get("functions", [])):
            item = MOD + "slimy_bone"
        result["name"] = item
    elif kind == "loot_table":
        result["value"] = item
    elif kind != "empty":
        raise ValueError(old)
    for key in ("weight", "quality"):
        if key in old:
            result[key] = old[key]
    if old.get("conditions"):
        result["conditions"] = [condition(c) for c in old["conditions"]]
    converted = [f for fn in old.get("functions", []) for f in functions(fn, item)]
    if converted:
        result["functions"] = converted
    return result


def table(path):
    pools = []
    source = json.loads(path.read_text()).get("pools", [])
    shared = any(c["condition"] == MOD + "shared_pool" for pool in source for c in pool.get("conditions", []))
    for old in source:
        pool = {"rolls": number(old["rolls"])}
        if "bonus_rolls" in old:
            pool["bonus_rolls"] = number(old["bonus_rolls"])
        if old.get("conditions"):
            pool["conditions"] = [condition(c) for c in old["conditions"]]
        pool["entries"] = [entry(e) for e in old["entries"]]
        if shared:
            # The storage keys must survive pack edits that reorder pools or entries.
            pool["name"] = old["name"]
            for before, after in zip(old["entries"], pool["entries"]):
                if "entryName" in before:
                    after["entryName"] = before["entryName"]
        pools.append(pool)
    kind = {"entities": "entity", "loot": "chest", "animator": "generic"}[path.parent.name]
    return {"type": "minecraft:" + kind, "pools": pools}


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--check", action="store_true")
    args = parser.parse_args()
    files = sorted(SOURCE.rglob("*.json"))
    if not files:
        raise SystemExit(f"No loot tables in {SOURCE}")
    changed = 0
    for path in files:
        dest = TARGET / path.relative_to(SOURCE)
        text = json.dumps(table(path), indent=2) + "\n"
        if dest.exists() and dest.read_text() == text:
            continue
        changed += 1
        if not args.check:
            dest.parent.mkdir(parents=True, exist_ok=True)
            dest.write_text(text)
    print(f"{len(files)} tables, {changed} differences")
    return int(args.check and changed != 0)


if __name__ == "__main__":
    raise SystemExit(main())
