"""AoC 2015 - Day 5: Doesn't He Have Intern-Elves For This?"""

import re

VOWELS = set("aeiou")
FORBIDDEN = ("ab", "cd", "pq", "xy")

# 2-qism uchun: bir juftlik ikki marta (ustma-ust emas) va x?x ko'rinishi
PAIR_TWICE = re.compile(r"([a-z]{2}).*\1")
REPEAT_GAP = re.compile(r"([a-z]).\1")


def is_nice_part1(s: str) -> bool:
    # kamida 3 ta unli harf
    vowels = sum(1 for ch in s if ch in VOWELS)
    # ketma-ket ikki bir xil harf (aa, bb, ...)
    has_double = any(a == b for a, b in zip(s, s[1:]))
    # taqiqlangan juftliklar bo'lmasligi kerak
    has_forbidden = any(f in s for f in FORBIDDEN)
    return vowels >= 3 and has_double and not has_forbidden


def is_nice_part2(s: str) -> bool:
    return bool(PAIR_TWICE.search(s)) and bool(REPEAT_GAP.search(s))


def part1(text: str):
    return sum(is_nice_part1(line) for line in text.splitlines())


def part2(text: str):
    return sum(is_nice_part2(line) for line in text.splitlines())
