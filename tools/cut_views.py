"""Cuts the #40 window views (square tiles on magenta gutters).

    python tools/cut_views.py
"""
import numpy as np
from PIL import Image

from cut import SHEETS, save

VIEWS = ["sea", "mountains", "meadow", "autumn", "cherry", "aurora"]


def views():
    im = Image.open(SHEETS / "views.png").convert("RGB")
    a = np.array(im).astype(int)
    pink = (a[..., 0] > 200) & (a[..., 2] > 200) & (a[..., 1] < 80)
    w, h = im.size
    for i, n in enumerate(VIEWS):
        c, r = i % 3, i // 3
        x0, x1, y0, y1 = int(c * w / 3), int((c + 1) * w / 3), int(r * h / 2), int((r + 1) * h / 2)
        ys, xs = np.nonzero(~pink[y0:y1, x0:x1])
        box = (x0 + xs.min() + 6, y0 + ys.min() + 6, x0 + xs.max() - 6, y0 + ys.max() - 6)
        t = im.crop(box)
        side = min(t.size)
        t = t.crop(((t.width - side) // 2, (t.height - side) // 2, (t.width - side) // 2 + side, (t.height - side) // 2 + side))
        save(t.resize((256, 256), Image.LANCZOS), f"view_{n}")


if __name__ == "__main__":
    views()
    print("ok")
