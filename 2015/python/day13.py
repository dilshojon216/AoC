"""AoC 2015 - Day 13: Knights of the Dinner Table"""
import re
from itertools import permutations

LINE = re.compile(r"(\w+) would (gain|lose) (\d+) happiness units by sitting next to (\w+)\.")


def parse(text: str) -> dict:
    happy = {}
    for line in text.splitlines():
        m = LINE.match(line.strip())
        if not m:
            continue
        a, sign, n, b = m.groups()
        happy[(a, b)] = int(n) if sign == "gain" else -int(n)
    return happy


def best(happy: dict, guests: list) -> int:
    """Doira stol: birinchi mehmonni joyida qoldirib, qolganlarini aylantiramiz."""
    first, rest = guests[0], guests[1:]
    top = None
    for perm in permutations(rest):
        seats = (first,) + perm
        score = 0
        for i, a in enumerate(seats):
            b = seats[(i + 1) % len(seats)]  # o'ng qo'shni (doira)
            score += happy.get((a, b), 0) + happy.get((b, a), 0)
        top = score if top is None else max(top, score)
    return top


def part1(text: str):
    happy = parse(text)
    guests = sorted({a for a, _ in happy})
    return best(happy, guests)


def part2(text: str):
    # 2-qism: "Me" qo'shiladi, u bilan baxt hamma uchun 0 (get(..., 0) buni o'zi hal qiladi)
    happy = parse(text)
    guests = sorted({a for a, _ in happy}) + ["Me"]
    return best(happy, guests)
