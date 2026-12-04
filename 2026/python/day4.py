"""AoC 2026 - Day 4: Perilous Pier"""


def shortest_period(code: str) -> int:
    # p mos keladi, agar i % p bir xil bo'lgan o'rinlarda
    # ko'pi bilan bitta xil ma'lum rang uchrasa ('?' istalgan rang).
    for p in range(1, len(code)):
        if all(len(set(code[i::p]) - {"?"}) <= 1 for i in range(p)):
            return p
    return len(code)


def solution1(data: list[str]) -> int:
    return sum(shortest_period(line.strip()) for line in data if line.strip())


def solution2(data: list[str]) -> int:
    # Hamma qatorlar aslida bitta uzun barkod
    return shortest_period("".join(line.strip() for line in data))


def solve(data: list[str]) -> None:
    print(f"PART-1:{solution1(data)}")
    print(f"PART-2:{solution2(data)}")
