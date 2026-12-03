"""AoC 2015 - Day 25: Let It Snow"""
import re

FIRST, MULT, MOD = 20151125, 252533, 33554393


def code(row: int, col: int) -> int:
    diagonal = row + col - 1
    index = diagonal * (diagonal - 1) // 2 + col
    # index-chi kod = FIRST * MULT^(index-1) mod MOD
    return FIRST * pow(MULT, index - 1, MOD) % MOD


def part1(text: str):
    return code(*map(int, re.findall(r"\d+", text)))


def part2(text: str):
    return "yo'q (49 yulduz kerak)"
