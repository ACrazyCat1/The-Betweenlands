#!/usr/bin/env python3
"""Convert Minecraft 1.12.2 .lang files into Minecraft 1.21.1 language JSON."""

import argparse
import json
import sys
from pathlib import Path


BLOCK_TRANSLATION_KEYS = {
    "tile.thebetweenlands.betweenstone.name": "block.thebetweenlands.betweenstone",
}


def read_translations(source: Path) -> dict[str, str]:
    translations: dict[str, str] = {}
    with source.open(encoding="utf-8-sig") as lines:
        for line_number, line in enumerate(lines, start=1):
            line = line.removesuffix("\n")
            if not line.strip() or line.startswith("#"):
                continue

            key, separator, value = line.partition("=")
            if not separator:
                print(f"{source}:{line_number}: skipping line without '='", file=sys.stderr)
                continue

            key = BLOCK_TRANSLATION_KEYS.get(key, key)
            # Legacy language loading keeps the last value for duplicate keys.
            if key in translations and translations[key] != value:
                print(f"{source}:{line_number}: replacing duplicate key {key!r}", file=sys.stderr)
            translations[key] = value
    return translations


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("source", type=Path, help="directory containing the legacy .lang files")
    parser.add_argument("destination", type=Path, help="directory for the generated .json files")
    args = parser.parse_args()

    sources = sorted(args.source.glob("*.lang"))
    if not sources:
        parser.error(f"no .lang files found in {args.source}")

    args.destination.mkdir(parents=True, exist_ok=True)
    for source in sources:
        translations = read_translations(source)
        destination = args.destination / f"{source.stem.lower()}.json"
        if destination.name == "en_us.json":
            translations["generator.thebetweenlands.debug"] = "Betweenlands Debug"
        destination.write_text(
            json.dumps(translations, ensure_ascii=False, indent=2) + "\n",
            encoding="utf-8",
        )
        print(f"{destination.name}: {len(translations)} translations")


if __name__ == "__main__":
    main()
