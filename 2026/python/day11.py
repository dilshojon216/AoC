"""AoC 2026 - Day 11: Sprawling Warehouse"""

START = 2026


def parse(data: list[str]) -> list[tuple[str, int, str, int]]:
    """Har bir qator -> (amal, X, shart belgisi, Y).

    amal: "+" (acc = acc + X) yoki "-" (acc = X - acc); shartsiz qatorda belgi "".
    """
    program = []
    for line in data:
        words = line.split()
        if not words:
            continue
        if words[2] == "acc":  # acc = acc + X
            op, x = "+", int(words[4])
        else:  # acc = X - acc
            op, x = "-", int(words[2])
        sign, y = "", 0
        if "if" in words:
            at = words.index("if")
            sign, y = words[at + 2], int(words[at + 3])
        program.append((op, x, sign, y))
    return program


def run(program, acc: int) -> int:
    for op, x, sign, y in program:
        if sign == "<" and not acc < y or sign == ">" and not acc > y:
            continue
        acc = acc + x if op == "+" else x - acc
    return acc


def solution1(data: list[str]) -> int:
    return run(parse(data), START)


INF = 10**18  # "cheksiz" o'rniga: kiritmadagi sonlardan ancha katta


def merge(spans: list[list[int]]) -> list[list[int]]:
    """Kesishgan yoki yonma-yon oraliqlarni birlashtiradi."""
    spans.sort()
    out: list[list[int]] = []
    for a, b in spans:
        if out and a <= out[-1][1] + 1:
            out[-1][1] = max(out[-1][1], b)
        else:
            out.append([a, b])
    return out


def clip(spans, lo: int, hi: int) -> list[list[int]]:
    return [[max(a, lo), min(b, hi)] for a, b in spans if max(a, lo) <= min(b, hi)]


def preimage(program, target: int) -> list[list[int]]:
    """Oxiridan boshiga: qaysi boshlang'ich qiymatlar `target`ga olib keladi."""
    spans = [[target, target]]
    for op, x, sign, y in reversed(program):
        # buyruq bajarilgan bo'lsa, undan oldingi qiymat qanday edi
        moved = [[a - x, b - x] for a, b in spans] if op == "+" else [[x - b, x - a] for a, b in spans]
        if sign == "":
            spans = merge(moved)
            continue
        run_zone = (-INF, y - 1) if sign == "<" else (y + 1, INF)
        skip_zone = (y, INF) if sign == "<" else (-INF, y)
        spans = merge(clip(spans, *skip_zone) + clip(moved, *run_zone))
    return spans


def solution2(data: list[str]) -> int:
    return sum(b - a + 1 for a, b in preimage(parse(data), START))


def solve(data: list[str]) -> None:
    print(f"PART-1:{solution1(data)}")
    print(f"PART-2:{solution2(data)}")


if __name__ == "__main__":
    # o'zimiz tuzgan kichik misol: 2026 -> 2036 -> -1936 -> -1936 (oxirgi shart bajarilmaydi)
    demo = ["acc = acc + 10", "acc = 100 - acc if acc > 50", "acc = acc + 7 if acc > 70"]
    print(solution1(demo))
    # 2-qism: 2026 ga olib keladiganlar 2025, 2026, 2974, 2975 -> 4
    print(solution2(["acc = 5000 - acc if acc > 2500", "acc = acc + 1 if acc < 2026"]))
