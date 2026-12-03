"""AoC 2026 - Day 1: Dusty Shed"""
from collections import Counter


def count_ids(data: list[str]) -> Counter:
    return Counter(int(line) for line in data if line.strip())


def product(ids) -> int:
    result = 1
    for value in ids:
        result *= value
    return result


def solution1(data: list[str]) -> int:
    # Eng ko'p uchraydigan 3 ta ID ni ko'paytiramiz
    counts = count_ids(data)
    return product(value for value, _ in counts.most_common(3))


def solution2(data: list[str]) -> int:
    # Eng kam uchraydigan 3 ta ID ni ko'paytiramiz
    counts = count_ids(data)
    least3 = sorted(counts.items(), key=lambda kv: kv[1])[:3]
    return product(value for value, _ in least3)


def solve(data: list[str]) -> None:
    print(f"PART-1:{solution1(data)}")
    print(f"PART-2:{solution2(data)}")
