"""AoC 2015 - Day 16: Aunt Sue"""
import re

# MFCSAM ko'rsatgan natija
TAPE = {
    "children": 3, "cats": 7, "samoyeds": 2, "pomeranians": 3, "akitas": 0,
    "vizslas": 0, "goldfish": 5, "trees": 3, "cars": 2, "perfumes": 1,
}


def parse(text: str):
    # {raqam: {narsa: soni}}; har bir Sue haqida faqat 3 ta narsa ma'lum
    sues = {}
    for line in text.splitlines():
        m = re.match(r"Sue (\d+): (.*)", line)
        if m:
            sues[int(m[1])] = {k: int(v) for k, v in re.findall(r"(\w+): (\d+)", m[2])}
    return sues


def exact(key: str, have: int) -> bool:
    return TAPE[key] == have


def find(text: str, ok) -> int:
    # Xotirada yo'q narsalar tekshirilmaydi: faqat ma'lumlari mos kelsa yetarli
    for n, props in parse(text).items():
        if all(ok(k, v) for k, v in props.items()):
            return n
    return -1


def part1(text: str):
    return find(text, exact)


def ranged(key: str, have: int) -> bool:
    # cats/trees -> ko'proq, pomeranians/goldfish -> kamroq, qolganlari aynan teng
    if key in ("cats", "trees"):
        return have > TAPE[key]
    if key in ("pomeranians", "goldfish"):
        return have < TAPE[key]
    return exact(key, have)


def part2(text: str):
    return find(text, ranged)
