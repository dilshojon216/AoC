"""AoC 2015 - Day 6: Probably a Fire Hazard"""

import re

LINE = re.compile(r"(turn on|turn off|toggle) (\d+),(\d+) through (\d+),(\d+)")
SIZE = 1000


def parse(text: str):
    # har bir qatordan buyruq va to'rtburchak burchaklarini ajratamiz
    for line in text.splitlines():
        cmd, x1, y1, x2, y2 = LINE.fullmatch(line).groups()
        yield cmd, int(x1), int(y1), int(x2), int(y2)


def part1(text: str):
    # 1000x1000 panjara bitta tekis ro'yxatda: index = x*1000 + y
    grid = bytearray(SIZE * SIZE)
    for cmd, x1, y1, x2, y2 in parse(text):
        for x in range(x1, x2 + 1):
            row = x * SIZE
            for i in range(row + y1, row + y2 + 1):
                if cmd == "turn on":
                    grid[i] = 1
                elif cmd == "turn off":
                    grid[i] = 0
                else:  # toggle
                    grid[i] ^= 1
    return sum(grid)


def part2(text: str):
    # 2-qism: har bir chiroqning yorqinligi (0 dan pastga tushmaydi)
    grid = [0] * (SIZE * SIZE)
    for cmd, x1, y1, x2, y2 in parse(text):
        for x in range(x1, x2 + 1):
            row = x * SIZE
            for i in range(row + y1, row + y2 + 1):
                if cmd == "turn on":
                    grid[i] += 1
                elif cmd == "turn off":
                    grid[i] = max(0, grid[i] - 1)
                else:  # toggle
                    grid[i] += 2
    return sum(grid)
