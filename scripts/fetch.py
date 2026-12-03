#!/usr/bin/env python3
"""AoC input va masala matnini yuklab, lokal saqlaydi (ikkalasi ham git'ga kirmaydi).

    python3 scripts/fetch.py 2026 4             # input + masala matni
    python3 scripts/fetch.py 2026 4 --refresh   # 2-qism ochilgach matnni qayta olish

Session cookie: ~/.config/aoc/session (yoki AOC_SESSION muhit o'zgaruvchisi).
"""
import argparse
import os
import sys
import time
import urllib.error
import urllib.request
from html.parser import HTMLParser
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
CONFIG = Path.home() / ".config" / "aoc"
MIN_GAP = 5  # so'rovlar orasidagi eng kam pauza, soniya
AGENT = "aoc-fetch-script/1.0 " + os.environ.get("AOC_CONTACT", "(personal use)")


def session() -> str:
    value = os.environ.get("AOC_SESSION", "")
    if not value and (CONFIG / "session").exists():
        value = (CONFIG / "session").read_text()
    value = value.strip().removeprefix("session=")
    if not value:
        sys.exit(f"Session cookie topilmadi: {CONFIG / 'session'}")
    return value


def get(path: str) -> str:
    stamp = CONFIG / "last_request"
    if stamp.exists():
        time.sleep(max(0.0, MIN_GAP - (time.time() - stamp.stat().st_mtime)))
    request = urllib.request.Request(
        "https://adventofcode.com" + path,
        headers={"Cookie": f"session={session()}", "User-Agent": AGENT},
    )
    CONFIG.mkdir(parents=True, exist_ok=True)
    stamp.touch()
    try:
        with urllib.request.urlopen(request, timeout=30) as response:
            return response.read().decode()
    except urllib.error.HTTPError as error:
        hint = {
            400: "cookie noto'g'ri yoki eskirgan",
            404: "bu kun hali ochilmagan",
            500: "cookie noto'g'ri yoki eskirgan",
        }.get(error.code, error.reason)
        sys.exit(f"HTTP {error.code}: {hint}")
    except urllib.error.URLError as error:
        sys.exit(f"Ulanib bo'lmadi: {error.reason}")


class Article(HTMLParser):
    """<article> ichidagi matnni sodda markdown'ga o'giradi."""

    def __init__(self):
        super().__init__()
        self.parts = []
        self.inside = False
        self.pre = False

    def handle_starttag(self, tag, attrs):
        if tag == "article":
            self.inside = True
        if not self.inside:
            return
        if tag == "pre":
            self.pre = True
            self.parts.append("\n```\n")
        elif tag == "code" and not self.pre:
            self.parts.append("`")
        elif tag == "h2":
            self.parts.append("\n## ")
        elif tag == "li":
            self.parts.append("- ")

    def handle_endtag(self, tag):
        if not self.inside:
            return
        if tag == "article":
            self.inside = False
        elif tag == "pre":
            self.pre = False
            self.parts.append("```\n")
        elif tag == "code" and not self.pre:
            self.parts.append("`")
        elif tag in ("p", "h2", "ul"):
            self.parts.append("\n")

    def handle_data(self, data):
        if self.inside:
            self.parts.append(data)

    def text(self) -> str:
        return "".join(self.parts).strip() + "\n"


def main():
    parser = argparse.ArgumentParser(description="AoC input va masala matnini yuklaydi")
    parser.add_argument("year", type=int)
    parser.add_argument("day", type=int)
    parser.add_argument("--refresh", action="store_true", help="masala matnini qayta yuklash")
    args = parser.parse_args()
    if args.year < 2015 or not 1 <= args.day <= 25:
        sys.exit("Yil 2015 dan, kun 1..25 oralig'ida bo'lishi kerak")

    year = ROOT / str(args.year)
    data = year / "java" / "src" / "inputs" / f"input{args.day}.txt"
    story = year / "puzzles" / f"day{args.day}.md"
    base = f"/{args.year}/day/{args.day}"

    # input hech qachon o'zgarmaydi: bor bo'lsa qayta so'ralmaydi
    if data.exists() and data.stat().st_size:
        print(f"input bor:   {data.relative_to(ROOT)}")
    else:
        content = get(base + "/input")
        data.parent.mkdir(parents=True, exist_ok=True)
        data.write_text(content)
        print(f"input olindi: {data.relative_to(ROOT)} ({len(content.splitlines())} qator)")

    if story.exists() and not args.refresh:
        print(f"matn bor:    {story.relative_to(ROOT)}")
    else:
        article = Article()
        article.feed(get(base))
        story.parent.mkdir(parents=True, exist_ok=True)
        story.write_text(article.text())
        print(f"matn olindi: {story.relative_to(ROOT)}")


if __name__ == "__main__":
    main()
