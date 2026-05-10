"""Generate all placeholder assets and data files for Market Stalls.

For each StallVariant defined in StallVariant.java we emit:
  - assets/marketstalls/textures/block/<id>_top.png      (palette plank)
  - assets/marketstalls/textures/block/<id>_side.png     (palette plank with stripe)
  - assets/marketstalls/textures/block/<id>_front.png    (front face with sign tint)
  - assets/marketstalls/blockstates/<id>.json            (one variant per FACING value)
  - assets/marketstalls/models/block/<id>.json           (oriented_block parent)
  - assets/marketstalls/models/item/<id>.json            (parents the block model)
  - data/marketstalls/loot_tables/blocks/<id>.json       (drops itself)

Plus a single combined lang/en_us.json file for all stall display names + creative tab.

Textures are simple 16×16 grids constructed in pure Python (no Pillow/numpy required).
The "wood plank" base is the same for all variants; the "front" face overlays a tinted
banner so each stall is visually distinct in placement.
"""
import json
import struct
import zlib
from pathlib import Path

ROOT = Path(__file__).resolve().parent
RES = ROOT / "src/main/resources"

VARIANTS = [
    # Single market-stall block. Right-click opens a merchant UI directly — no villager
    # required. The warm-amber tint keeps it visually distinct from vanilla wood blocks.
    ("market_stall", "Market Stall", 0xCD853F),
]

# 16x16 base wood plank, hand-pixelated (16×16 of 4-byte RGBA values).
PLANK_BASE = (
    "DDDDDDDDDDDDDDDD"
    "DEDEEDEEDDEEDEED"
    "EEEEEEEEEEEEEEEE"
    "DEDEEDEEDDEEDEED"
    "EEEEEEEEEEEEEEEE"
    "DEDEEDEEDDEEDEED"
    "EEEEEEEEEEEEEEEE"
    "DEDEEDEEDDEEDEED"
    "DDDDDDDDDDDDDDDD"
    "DEDEEDEEDDEEDEED"
    "EEEEEEEEEEEEEEEE"
    "DEDEEDEEDDEEDEED"
    "EEEEEEEEEEEEEEEE"
    "DEDEEDEEDDEEDEED"
    "EEEEEEEEEEEEEEEE"
    "DEDEEDEEDDEEDEED"
)
# Two shades of brown for the plank base.
PLANK_DARK  = (0x6B, 0x4A, 0x32)   # "D"
PLANK_LIGHT = (0x8B, 0x60, 0x44)   # "E"


def png_bytes(rows):
    """Encode a list of 16 lists of 16 (R,G,B,A) tuples into a PNG."""
    width = height = 16
    raw = bytearray()
    for row in rows:
        raw.append(0)  # filter type: None
        for r, g, b, a in row:
            raw.extend((r, g, b, a))

    def chunk(tag, data):
        return (
            struct.pack(">I", len(data))
            + tag
            + data
            + struct.pack(">I", zlib.crc32(tag + data) & 0xFFFFFFFF)
        )

    sig = b"\x89PNG\r\n\x1a\n"
    ihdr = struct.pack(">IIBBBBB", width, height, 8, 6, 0, 0, 0)
    return (
        sig
        + chunk(b"IHDR", ihdr)
        + chunk(b"IDAT", zlib.compress(bytes(raw), 9))
        + chunk(b"IEND", b"")
    )


def base_plank_rows():
    rows = []
    for y in range(16):
        row = []
        for x in range(16):
            ch = PLANK_BASE[y * 16 + x]
            (r, g, b) = PLANK_DARK if ch == "D" else PLANK_LIGHT
            row.append((r, g, b, 255))
        rows.append(row)
    return rows


def tint_rgb(value):
    return ((value >> 16) & 0xFF, (value >> 8) & 0xFF, value & 0xFF)


def texture_top(tint):
    """Same as base plank, lightly tinted."""
    rows = base_plank_rows()
    tr, tg, tb = tint
    out = []
    for row in rows:
        new_row = []
        for (r, g, b, a) in row:
            new_row.append((
                (r + tr) // 2,
                (g + tg) // 2,
                (b + tb) // 2,
                a,
            ))
        out.append(new_row)
    return out


def texture_side(tint):
    """Plank with a colored band across rows 6–9."""
    rows = base_plank_rows()
    tr, tg, tb = tint
    for y in range(6, 10):
        for x in range(16):
            rows[y][x] = (tr, tg, tb, 255)
    return rows


def texture_front(tint):
    """Plank with colored band + dark border to suggest an awning sign."""
    rows = base_plank_rows()
    tr, tg, tb = tint
    for y in range(2, 7):
        for x in range(2, 14):
            rows[y][x] = (tr, tg, tb, 255)
    # Dark border around the awning rectangle.
    border = (max(0, tr - 60), max(0, tg - 60), max(0, tb - 60), 255)
    for x in range(2, 14):
        rows[2][x] = border
        rows[6][x] = border
    for y in range(2, 7):
        rows[y][2] = border
        rows[y][13] = border
    return rows


def blockstate_json(variant_id):
    """One variant entry per FACING direction; rotates the same model."""
    base = f"marketstalls:block/{variant_id}"
    return {
        "variants": {
            "facing=north": {"model": base},
            "facing=south": {"model": base, "y": 180},
            "facing=west":  {"model": base, "y": 270},
            "facing=east":  {"model": base, "y": 90},
        }
    }


def block_model_json(variant_id):
    """Cube model with separate textures for top/side/front."""
    return {
        "parent": "block/orientable",
        "textures": {
            "top":    f"marketstalls:block/{variant_id}_top",
            "front":  f"marketstalls:block/{variant_id}_front",
            "side":   f"marketstalls:block/{variant_id}_side",
        },
    }


def item_model_json(variant_id):
    return {"parent": f"marketstalls:block/{variant_id}"}


def loot_table_json(variant_id):
    return {
        "type": "minecraft:block",
        "pools": [
            {
                "rolls": 1,
                "entries": [{"type": "minecraft:item", "name": f"marketstalls:{variant_id}"}],
                "conditions": [{"condition": "minecraft:survives_explosion"}],
            }
        ],
    }


def main():
    tex_dir = RES / "assets/marketstalls/textures/block"
    bs_dir = RES / "assets/marketstalls/blockstates"
    bm_dir = RES / "assets/marketstalls/models/block"
    im_dir = RES / "assets/marketstalls/models/item"
    lt_dir = RES / "data/marketstalls/loot_tables/blocks"
    lang_dir = RES / "assets/marketstalls/lang"
    for d in (tex_dir, bs_dir, bm_dir, im_dir, lt_dir, lang_dir):
        d.mkdir(parents=True, exist_ok=True)

    lang = {"itemGroup.marketstalls.main": "Market Stalls"}

    for variant_id, display, tint_rgb_value in VARIANTS:
        tint = tint_rgb(tint_rgb_value)
        (tex_dir / f"{variant_id}_top.png").write_bytes(png_bytes(texture_top(tint)))
        (tex_dir / f"{variant_id}_side.png").write_bytes(png_bytes(texture_side(tint)))
        (tex_dir / f"{variant_id}_front.png").write_bytes(png_bytes(texture_front(tint)))
        (bs_dir / f"{variant_id}.json").write_text(json.dumps(blockstate_json(variant_id), indent=2))
        (bm_dir / f"{variant_id}.json").write_text(json.dumps(block_model_json(variant_id), indent=2))
        (im_dir / f"{variant_id}.json").write_text(json.dumps(item_model_json(variant_id), indent=2))
        (lt_dir / f"{variant_id}.json").write_text(json.dumps(loot_table_json(variant_id), indent=2))
        lang[f"block.marketstalls.{variant_id}"] = display
        lang[f"entity.minecraft.villager.marketstalls.{variant_id}"] = display + " Merchant"

    (lang_dir / "en_us.json").write_text(json.dumps(lang, indent=2, sort_keys=True))

    print(f"Wrote textures, models, blockstates, loot tables, and lang for {len(VARIANTS)} stalls.")


if __name__ == "__main__":
    main()
