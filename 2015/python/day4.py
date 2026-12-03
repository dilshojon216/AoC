"""AoC 2015 - Day 4: The Ideal Stocking Stuffer"""

import hashlib


def mine(key: str, prefix: str, start: int = 0) -> int:
    base = hashlib.md5(key.encode())
    n = start
    while True:
        # Kalit qismini qayta hisoblamaslik uchun tayyor holatdan nusxa olamiz
        h = base.copy()
        h.update(str(n).encode())
        if h.hexdigest().startswith(prefix):
            return n
        n += 1


def part1(text: str):
    return mine(text, "00000")


def part2(text: str):
    # 6 ta nol bilan boshlangan hash 5 ta nol bilan ham boshlanadi,
    # shuning uchun qidiruvni 1-qism javobidan davom ettiramiz
    return mine(text, "000000", mine(text, "00000"))
