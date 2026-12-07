"""AoC 2026 - Day 7: Lava Flows"""

import re

Point = tuple[int, int]

AT = re.compile(r"(\w+) is at (-?\d+),(-?\d+)")
OFFSET = re.compile(r"(\w+) is ([+-]\d+),([+-]\d+) from (\w+)")
BETWEEN = re.compile(r"(\w+) is between (\w+) and (\w+)")


def resolve(data: list[str]) -> dict[str, Point]:
    """Yangi nuqta chiqmay qolguncha ko'rsatmalarni takror-takror qo'llaydi.

    Bitta nom bir necha qatorda ta'riflanishi mumkin, shuning uchun
    nom bo'yicha lug'at emas, barcha qatorlar saqlanadi.
    """
    known: dict[str, Point] = {}
    pending = []
    for line in data:
        line = line.strip()
        if m := AT.fullmatch(line):
            known[m[1]] = (int(m[2]), int(m[3]))
        elif m := OFFSET.fullmatch(line):
            pending.append((m[1], (m[4],), (int(m[2]), int(m[3]))))
        elif m := BETWEEN.fullmatch(line):
            pending.append((m[1], (m[2], m[3]), None))

    changed = True
    while changed:
        changed = False
        for name, needs, offset in pending:
            if name in known or not all(n in known for n in needs):
                continue
            if offset is not None:
                x, y = known[needs[0]]
                known[name] = (x + offset[0], y + offset[1])
            else:
                (ax, ay), (bx, by) = known[needs[0]], known[needs[1]]
                assert (ax + bx) % 2 == 0 and (ay + by) % 2 == 0
                known[name] = ((ax + bx) // 2, (ay + by) // 2)
            changed = True
    return known


def solution1(data: list[str]) -> str:
    x, y = resolve(data)["SHOVEL"]
    return f"{x},{y}"


# Hisob tub modul bo'yicha: 1/2 ham aniq, yaxlitlash xatosi yo'q.
MOD = 1_000_000_007

Row = dict[str, int]


def equations(data: list[str]):
    """Har ko'rsatma bitta chiziqli tenglama: sum(coef * nuqta) = (x, y)."""
    for line in data:
        line = line.strip()
        row: Row = {}
        if m := AT.fullmatch(line):
            terms, value = [(m[1], 1)], (int(m[2]), int(m[3]))
        elif m := OFFSET.fullmatch(line):
            terms, value = [(m[1], 1), (m[4], -1)], (int(m[2]), int(m[3]))
        elif m := BETWEEN.fullmatch(line):
            terms, value = [(m[1], 2), (m[2], -1), (m[3], -1)], (0, 0)
        else:
            continue
        for name, coef in terms:
            row[name] = (row.get(name, 0) + coef) % MOD
        yield {n: c for n, c in row.items() if c}, [v % MOD for v in value]


def subtract(row: Row, value: list[int], other: Row, other_value: list[int], factor: int) -> None:
    """row -= factor * other"""
    for name, coef in other.items():
        row[name] = (row.get(name, 0) - factor * coef) % MOD
        if not row[name]:
            del row[name]
    for i in range(2):
        value[i] = (value[i] - factor * other_value[i]) % MOD


def eliminate(data: list[str]) -> dict[str, Point]:
    """Gauss-Jordan: bir-biriga bog'liq ko'rsatmalarni ham yechadi."""
    pivots: dict[str, tuple[Row, list[int]]] = {}
    for row, value in equations(data):
        for name in [n for n in row if n in pivots]:
            subtract(row, value, *pivots[name], row[name])
        if not row:
            assert value == [0, 0], "ko'rsatmalar bir-biriga zid"
            continue
        pivot = next(iter(row))
        inverse = pow(row[pivot], -1, MOD)
        row = {n: c * inverse % MOD for n, c in row.items()}
        value = [v * inverse % MOD for v in value]
        for other, other_value in pivots.values():
            if pivot in other:
                subtract(other, other_value, row, value, other[pivot])
        pivots[pivot] = (row, value)

    def signed(v: int) -> int:
        return v - MOD if v > MOD // 2 else v

    return {n: (signed(v[0]), signed(v[1])) for n, (row, v) in pivots.items() if len(row) == 1}


def solution2(data: list[str]) -> str:
    x, y = eliminate(data)["X"]
    return f"{x},{y}"


def solve(data: list[str]) -> None:
    print(f"PART-1:{solution1(data)}")
    print(f"PART-2:{solution2(data)}")
