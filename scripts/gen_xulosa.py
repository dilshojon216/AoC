#!/usr/bin/env python3
"""Animatsiya sahifalaridagi (docs/) "Xulosa" bo'limini <yil>/xulosa/day<N>.md ga ko'chiradi.

Faqat docs/ dan o'qiydi: u yerda puzzle input o'rniga demo ma'lumot ishlatilgan.
Ishga tushirish:  python3 scripts/gen_xulosa.py
"""
import html
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SITE = "https://dilshojon216.github.io/AoC"
SOURCES = {"Java": "java/src/day{d}/Day{d}.java", "Python": "python/day{d}.py",
           "Go": "go/days/day{d}.go", "Rust": "rust/src/days/day{d}.rs"}


def to_markdown(item: str) -> str:
    codes = []

    def keep(match):
        text = html.unescape(re.sub(r"<[^>]+>", "", match.group(1)))
        codes.append(f"`` {text} ``" if "`" in text else f"`{text}`")
        return f"\x00{len(codes) - 1}\x00"

    item = re.sub(r"<(?:code|kbd)\b[^>]*>(.*?)</(?:code|kbd)>", keep, item, flags=re.S)
    item = re.sub(r"<(?:b|strong)\b[^>]*>(.*?)</(?:b|strong)>", r"**\1**", item, flags=re.S)
    item = re.sub(r"<(?:i|em)\b[^>]*>(.*?)</(?:i|em)>", r"*\1*", item, flags=re.S)
    item = html.unescape(re.sub(r"</?[a-zA-Z][^>]*>", " ", item))
    item = " ".join(item.split()).replace("<", "&lt;")
    return re.sub("\x00(\\d+)\x00", lambda m: codes[int(m.group(1))], item)


def main() -> None:
    written = 0
    for page in sorted(ROOT.glob("docs/20??/day*.html")):
        year, day = page.parent.name, int(page.stem[3:])
        source = page.read_text()
        section = re.search(r'<section class="lessons".*?</section>', source, flags=re.S)
        if not section:
            print("Xulosa topilmadi:", page.relative_to(ROOT))
            continue
        items = [to_markdown(i) for i in re.findall(r"<li\b[^>]*>(.*?)</li>", section.group(0), flags=re.S)]
        title = re.search(r"<h1[^>]*>(.*?)</h1>", source, flags=re.S)
        name = " ".join(html.unescape(re.sub(r"<[^>]+>", "", title.group(1))).split())
        links = [f"[{lang}](../{path.format(d=day)})" for lang, path in SOURCES.items()
                 if (ROOT / year / path.format(d=day)).exists()]
        md = [f"# 📝 {year} · {day}-kun: {name}", "",
              f"[⬅️ {year}-yil](../README.md) · [▶️ Animatsiya]({SITE}/{year}/day{day}.html) · "
              f"[Masala sharti](https://adventofcode.com/{year}/day/{day})", "",
              "**Kod:** " + " · ".join(links), "",
              "## Xulosa: bu masaladan nimalarni o'rgandik", "",
              *[f"{n}. {text}" for n, text in enumerate(items, 1)], "",
              "> Sonli misollar animatsiyadagi demo ma'lumotga tegishli.", ""]
        target = ROOT / year / "xulosa" / f"day{day}.md"
        target.parent.mkdir(exist_ok=True)
        target.write_text("\n".join(md))
        written += 1
    print(f"{written} ta xulosa yozildi")


if __name__ == "__main__":
    main()
