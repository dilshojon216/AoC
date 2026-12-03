"""AoC 2015 - Day 21: RPG Simulator 20XX"""
import re
from itertools import combinations

WEAPONS = [(8, 4, 0), (10, 5, 0), (25, 6, 0), (40, 7, 0), (74, 8, 0)]
# (0, 0, 0): zirh ixtiyoriy
ARMORS = [(0, 0, 0), (13, 0, 1), (31, 0, 2), (53, 0, 3), (75, 0, 4), (102, 0, 5)]
RINGS = [(25, 1, 0), (50, 2, 0), (100, 3, 0), (20, 0, 1), (40, 0, 2), (80, 0, 3)]


def wins(hp, damage, armor, boss_hp, boss_damage, boss_armor) -> bool:
    mine = max(1, damage - boss_armor)
    his = max(1, boss_damage - armor)
    # nechta zarbada o'ldirishini solishtiramiz (o'yinchi birinchi uradi)
    return (boss_hp + mine - 1) // mine <= (hp + his - 1) // his


def loadouts():
    rings = [c for n in range(3) for c in combinations(RINGS, n)]
    for weapon in WEAPONS:
        for armor in ARMORS:
            for pair in rings:
                yield tuple(map(sum, zip(weapon, armor, *pair)))


def part1(text: str):
    boss = tuple(map(int, re.findall(r"\d+", text)))
    return min(cost for cost, d, a in loadouts() if wins(100, d, a, *boss))


def part2(text: str):
    boss = tuple(map(int, re.findall(r"\d+", text)))
    # eng qimmat, lekin baribir yutqazadigan to'plam
    return max(cost for cost, d, a in loadouts() if not wins(100, d, a, *boss))
