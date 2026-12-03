"""AoC 2015 - Day 3: Perfectly Spherical Houses in a Vacuum"""

MOVES = {"^": (0, 1), "v": (0, -1), ">": (1, 0), "<": (-1, 0)}


def visit(directions: str) -> set:
    # (0, 0) uyi har doim sovg'a oladi
    x, y = 0, 0
    seen = {(x, y)}
    for ch in directions:
        dx, dy = MOVES[ch]
        x, y = x + dx, y + dy
        seen.add((x, y))
    return seen


def part1(text: str):
    return len(visit(text))


def part2(text: str):
    # Juft qadamlar Santaga, toq qadamlar Robo-Santaga
    return len(visit(text[0::2]) | visit(text[1::2]))
