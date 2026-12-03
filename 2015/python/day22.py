"""AoC 2015 - Day 22: Wizard Simulator 20XX"""
import heapq
import re

# nom: (narx, zarar, davolash, shield, poison, recharge)
SPELLS = [(53, 4, 0, 0, 0, 0), (73, 2, 2, 0, 0, 0), (113, 0, 0, 6, 0, 0),
          (173, 0, 0, 0, 6, 0), (229, 0, 0, 0, 0, 5)]


def tick(mana, boss, shield, poison, recharge):
    """Har navbat boshida ta'sirlar ishlaydi."""
    armor = 7 if shield else 0
    if poison:
        boss -= 3
    if recharge:
        mana += 101
    return armor, mana, boss, max(0, shield - 1), max(0, poison - 1), max(0, recharge - 1)


def cheapest(hp, mana, boss_hp, boss_damage, hard=False):
    # Dijkstra: sarflangan mana bo'yicha eng arzon holat birinchi chiqadi
    queue = [(0, hp, mana, boss_hp, 0, 0, 0)]
    seen = set()
    while queue:
        spent, hp, mana, boss, shield, poison, recharge = heapq.heappop(queue)
        if boss <= 0:
            return spent
        state = (hp, mana, boss, shield, poison, recharge)
        if state in seen:
            continue
        seen.add(state)
        # o'yinchi navbati; qiyin rejimda avval 1 HP ketadi
        if hard:
            hp -= 1
            if hp <= 0:
                continue
        _, mana, boss, shield, poison, recharge = tick(mana, boss, shield, poison, recharge)
        if boss <= 0:
            return spent
        for cost, damage, heal, s, p, r in SPELLS:
            if cost > mana or (s and shield) or (p and poison) or (r and recharge):
                continue
            h, m, b = hp + heal, mana - cost, boss - damage
            # boss navbati
            armor, m, b, s2, p2, r2 = tick(m, b, s or shield, p or poison, r or recharge)
            if b > 0:
                h -= max(1, boss_damage - armor)
                if h <= 0:
                    continue
            heapq.heappush(queue, (spent + cost, h, m, b, s2, p2, r2))
    return -1


def part1(text: str):
    return cheapest(50, 500, *map(int, re.findall(r"\d+", text)))


def part2(text: str):
    return cheapest(50, 500, *map(int, re.findall(r"\d+", text)), hard=True)
