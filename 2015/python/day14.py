"""AoC 2015 - Day 14: Reindeer Olympics"""
import re

RACE_SECONDS = 2503
PATTERN = re.compile(r"(\w+) can fly (\d+) km/s for (\d+) seconds, but then must rest for (\d+) seconds\.")


def parse(text: str):
    # (ism, tezlik, uchish vaqti, dam olish vaqti)
    return [(m[1], int(m[2]), int(m[3]), int(m[4])) for m in PATTERN.finditer(text)]


def distance(speed: int, fly: int, rest: int, t: int) -> int:
    # To'liq sikllar + oxirgi chala sikldagi uchish soniyalari
    full_cycles, left = divmod(t, fly + rest)
    return (full_cycles * fly + min(left, fly)) * speed


def part1(text: str, t: int = RACE_SECONDS):
    return max(distance(s, f, r, t) for _, s, f, r in parse(text))


def part2(text: str, t: int = RACE_SECONDS):
    herd = parse(text)
    points = [0] * len(herd)
    for sec in range(1, t + 1):
        dists = [distance(s, f, r, sec) for _, s, f, r in herd]
        lead = max(dists)
        # Teng peshqadamlarning hammasi ochko oladi
        for i, d in enumerate(dists):
            if d == lead:
                points[i] += 1
    return max(points)
