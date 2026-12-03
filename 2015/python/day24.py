"""AoC 2015 - Day 24: It Hangs in the Balance"""
from itertools import combinations
from math import prod


def splits(weights, target, groups) -> bool:
    """weights ni har biri target og'irlikdagi groups ta guruhga bo'lish mumkinmi."""
    if groups == 1:
        return sum(weights) == target
    # birinchi yuk qaysidir guruhda bo'lishi shart: faqat shu guruhni qidiramiz
    first, rest = weights[0], weights[1:]
    for size in range(len(rest) + 1):
        for others in combinations(range(len(rest)), size):
            if first + sum(rest[i] for i in others) == target:
                left = [w for i, w in enumerate(rest) if i not in others]
                if splits(left, target, groups - 1):
                    return True
    return False


def solve(text: str, count: int) -> int:
    weights = [int(x) for x in text.split()]
    target, remainder = divmod(sum(weights), count)
    assert remainder == 0
    # eng kam yukli guruhdan boshlaymiz, ular ichida eng kichik ko'paytma
    for size in range(1, len(weights)):
        groups = [g for g in combinations(weights, size) if sum(g) == target]
        for group in sorted(groups, key=prod):
            if splits([w for w in weights if w not in group], target, count - 1):
                return prod(group)
    return -1


def part1(text: str):
    return solve(text, 3)


def part2(text: str):
    return solve(text, 4)
