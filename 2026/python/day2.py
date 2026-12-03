"""AoC 2026 - Day 2: Fulminating Farmland"""

from collections import Counter

# Nuqtalar shu tartibda takrorlanadi; robot qizildan (r) boshlaydi
WAYPOINTS = "roygbv"


def distance(cur: int, color: str) -> int:
    # cur dan keyingi `color` nuqtasigacha masofa: 1..6 (xuddi shu rangga to'liq sikl = 6)
    return (WAYPOINTS.index(color) - cur) % len(WAYPOINTS) or len(WAYPOINTS)


def total_distance(program: str) -> int:
    total, cur = 0, 0
    for c in program:
        if c not in WAYPOINTS:  # bo'shliq va qator oxirlari
            continue
        total += distance(cur, c)
        cur = WAYPOINTS.index(c)
    return total


def solution1(data: list[str]) -> int:
    return total_distance("".join(data))


def max_distance(program: str) -> int:
    # Har qadamda qolgan ranglar ichidan eng uzoq masofa beradiganini tanlaymiz (greedy).
    # Masofalar har xil (1..6), shuning uchun tanlov doim yagona.
    left = Counter(c for c in program if c in WAYPOINTS)
    total, cur = 0, 0
    while left:
        color = max(left, key=lambda c: distance(cur, c))
        total += distance(cur, color)
        cur = WAYPOINTS.index(color)
        left[color] -= 1
        if left[color] == 0:
            del left[color]
    return total


def solution2(data: list[str]) -> int:
    return max_distance("".join(data))


def solve(data: list[str]) -> None:
    print(f"PART-1:{solution1(data)}")
    print(f"PART-2:{solution2(data)}")
