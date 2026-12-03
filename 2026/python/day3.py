"""AoC 2026 - Day 3: Foggy Forest"""
from itertools import combinations


def count_squares(grid: list[str]) -> int:
    # Yuqori tomonni tanlaymiz (bir qatordagi ikki daraxt, oralig'i d),
    # keyin d qator pastda o'sha ikki ustunda ham daraxt borligini tekshiramiz.
    count = 0
    for r, row in enumerate(grid):
        trees = [c for c, ch in enumerate(row) if ch == "#"]
        for a, b in combinations(trees, 2):
            below = r + b - a
            if below < len(grid) and grid[below][a] == "#" and grid[below][b] == "#":
                count += 1
    return count


def solution1(data: list[str]) -> int:
    return count_squares([line.strip() for line in data if line.strip()])


def count_rotated_squares(grid: list[str]) -> int:
    # Har qanday burilishdagi kvadratlar: p -> q ni tomon deb olamiz,
    # qolgan ikki burchak shu vektorni 90 gradusga burish bilan topiladi.
    trees = {(r, c) for r, row in enumerate(grid) for c, ch in enumerate(row) if ch == "#"}
    found = 0
    for pr, pc in trees:
        for qr, qc in trees:
            dr, dc = qr - pr, qc - pc
            if (dr or dc) and (qr + dc, qc - dr) in trees and (pr + dc, pc - dr) in trees:
                found += 1
    # Har bir kvadrat 4 ta tomoni orqali 4 marta sanaladi
    return found // 4


def solution2(data: list[str]) -> int:
    return count_rotated_squares([line.strip() for line in data if line.strip()])


def solve(data: list[str]) -> None:
    print(f"PART-1:{solution1(data)}")
    print(f"PART-2:{solution2(data)}")
