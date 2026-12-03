"""AoC 2015 - Day 18: Like a GIF For Your Yard"""

STEPS = 100


def parse(text: str):
    # Yoniq chiroqlar to'plami: {(qator, ustun)}
    lines = text.split()
    on = {(r, c) for r, line in enumerate(lines) for c, ch in enumerate(line) if ch == "#"}
    return on, len(lines), len(lines[0])


def step(on: set, rows: int, cols: int) -> set:
    # Hamma chiroq bir vaqtda yangilanadi: eski to'plamdan o'qib, yangisini quramiz
    nxt = set()
    for r in range(rows):
        for c in range(cols):
            n = sum((r + dr, c + dc) in on
                    for dr in (-1, 0, 1) for dc in (-1, 0, 1) if dr or dc)
            # Chegaradan tashqaridagilar to'plamda yo'q, ya'ni "o'chiq"
            if n == 3 or (n == 2 and (r, c) in on):
                nxt.add((r, c))
    return nxt


def run(text: str, steps: int, stuck_corners: bool) -> int:
    on, rows, cols = parse(text)
    # 2-qism: to'rt burchakdagi chiroq doim yoniq (boshida ham, har qadamdan keyin ham)
    corners = {(0, 0), (0, cols - 1), (rows - 1, 0), (rows - 1, cols - 1)} if stuck_corners else set()
    on |= corners
    for _ in range(steps):
        on = step(on, rows, cols) | corners
    return len(on)


def part1(text: str, steps: int = STEPS):
    return run(text, steps, False)


def part2(text: str, steps: int = STEPS):
    return run(text, steps, True)
