"""AoC 2015 - Day 19: Medicine for Rudolph"""
import re
from collections import defaultdict


def parse(text: str):
    lines = text.strip().splitlines()
    rules = [tuple(line.split(" => ")) for line in lines if " => " in line]
    # Molekula: qoidalardan keyingi oxirgi qator
    return rules, lines[-1].strip()


def replace_once(rules, molecule: str) -> set:
    # Bitta almashtirish bilan hosil bo'ladigan barcha HAR XIL molekulalar
    result = set()
    for src, dst in rules:
        # src ning har bir uchrashi (ustma-ust tushsa ham) alohida variant
        i = molecule.find(src)
        while i >= 0:
            result.add(molecule[:i] + dst + molecule[i + len(src):])
            i = molecule.find(src, i + 1)
    return result


def part1(text: str):
    rules, molecule = parse(text)
    return len(replace_once(rules, molecule))


def atoms(molecule: str) -> list:
    return re.findall(r"[A-Z][a-z]?|e", molecule)


def build_grammar(rules):
    """Qoidalarni ikkilik ko'rinishga keltiramiz: A -> B C (narx), unit: A -> B (narx 1)."""
    binary, unit = defaultdict(list), defaultdict(list)
    for src, dst in rules:
        parts = atoms(dst)
        if len(parts) == 1:
            unit[parts[0]].append(src)
            continue
        head, cost = src, 1
        # Uzun o'ng tomon zanjirga bo'linadi; narx faqat birinchi bo'g'inda
        while len(parts) > 2:
            rest = "+".join(parts[1:])
            binary[(parts[0], rest)].append((head, cost))
            head, cost, parts = rest, 0, parts[1:]
        binary[(parts[0], parts[1])].append((head, cost))
    return binary, unit


def relax(cell: dict, symbol: str, cost: int) -> bool:
    if cost < cell.get(symbol, cost + 1):
        cell[symbol] = cost
        return True
    return False


def close_units(cell: dict, unit) -> None:
    todo = list(cell)
    while todo:
        b = todo.pop()
        for a in unit.get(b, ()):
            if relax(cell, a, cell[b] + 1):
                todo.append(a)


def min_steps(rules, molecule: str) -> int:
    # CYK: cell[i][n] = i dan boshlangan n ta atomni qaysi belgidan, necha qadamda yasash mumkin
    binary, unit = build_grammar(rules)
    tokens = atoms(molecule)
    size = len(tokens)
    table = [[{} for _ in range(size + 1)] for _ in range(size)]
    for n in range(1, size + 1):
        for i in range(size - n + 1):
            cell = table[i][n]
            if n == 1:
                cell[tokens[i]] = 0
            for k in range(1, n):
                left, right = table[i][k], table[i + k][n - k]
                if not left or not right:
                    continue
                for b, cb in left.items():
                    for c, cc in right.items():
                        for a, w in binary.get((b, c), ()):
                            relax(cell, a, cb + cc + w)
            close_units(cell, unit)
    return table[0][size].get("e", -1)


def part2(text: str):
    return min_steps(*parse(text))
