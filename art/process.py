from PIL import Image
from pathlib import Path

ART = Path(__file__).parent.parent  # images live in market-stalls/
ROOT = Path(__file__).parent.parent
OUT = ROOT / "src/main/resources/assets/marketstalls/textures/block"
OUT.mkdir(parents=True, exist_ok=True)

# Image 1 -> top, Image 2 -> side, Image 3 -> front
mapping = {
    "Generated image 1.png": "market_stall_top.png",
    "Generated image 2.png": "market_stall_side.png",
    "Generated image 3.png": "market_stall_front.png",
}

def crop_to_content(img: Image.Image) -> Image.Image:
    img = img.convert("RGBA")
    alpha = img.split()[-1]
    bbox = alpha.getbbox()
    return img.crop(bbox) if bbox else img

def make_square(img: Image.Image) -> Image.Image:
    w, h = img.size
    s = max(w, h)
    canvas = Image.new("RGBA", (s, s), (0, 0, 0, 0))
    canvas.paste(img, ((s - w) // 2, (s - h) // 2), img)
    return canvas

for src_name, dst_name in mapping.items():
    src = ART / src_name
    img = Image.open(src)
    img = crop_to_content(img)
    img = make_square(img)
    img = img.resize((16, 16), Image.NEAREST)
    out = OUT / dst_name
    img.save(out, "PNG")
    print(f"{src_name} -> {out} ({img.size})")
