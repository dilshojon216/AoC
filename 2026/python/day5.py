"""AoC 2026 - Day 5: Rhythmic Factory"""

from math import inf


def press(value: int, button: str) -> int:
    """Ekrandagi `value` ga bitta tugma bosilgandan keyingi son."""
    op = button.strip("[]")
    if op == "oct":
        return int(f"{value:o}")
    if op == "bksp":
        return value // 10
    if "->" in op:
        old, new = op.split("->")
        return int(str(value).replace(old, new))
    if op[0] == "*":
        return value * int(op[1:])
    if op[0] == "/":
        return value // int(op[1:])
    return int(str(value) + op)  # int("09") == 9, ya'ni boshdagi 0 yo'qoladi


SCREEN_MAX = 9999  # 2-qism: ekranga ko'pi bilan 4 xonali son sig'adi


def reachable(buttons: list[str], presses: float = inf, limit: float = inf) -> set[int]:
    """0 dan boshlab hosil bo'ladigan sonlar. `limit` dan oshiradigan tugma ishlamaydi."""
    seen = {0}
    frontier = {0}
    while frontier and presses > 0:
        results = {press(v, b) for v in frontier for b in buttons}
        frontier = {r for r in results if r <= limit} - seen
        seen |= frontier
        presses -= 1
    return seen


def solution1(data: list[str]) -> int:
    return sum(reachable(" ".join(data).split(), presses=3))


def solution2(data: list[str]) -> int:
    return sum(reachable(" ".join(data).split(), limit=SCREEN_MAX))


def solve(data: list[str]) -> None:
    print(f"PART-1:{solution1(data)}")
    print(f"PART-2:{solution2(data)}")
