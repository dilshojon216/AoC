"""2016, 1-kun: No Time for a Taxicab. Python 3."""
from pathlib import Path

INPUT = Path(__file__).resolve().parent.parent / "java" / "src" / "inputs" / "input1.txt"

# yo'nalish raqami:  0=Shimol  1=Sharq  2=Janub  3=G'arb
# har biri:          (x o'zgarishi, y o'zgarishi) bitta qadam uchun
MOVES = [(0, 1), (1, 0), (0, -1), (-1, 0)]


def part1(text: str) -> int:
    x, y = 0, 0
    direction = 0  # boshida Shimol

    for step in text.strip().split(", "):
        turn = step[0]          # "R" yoki "L"
        length = int(step[1:])  # qolgan raqamlar, masalan "25" -> 25

        # o'ngga +1, chapga -1; % 4 raqamni 0..3 ichida ushlab turadi
        if turn == "R":
            direction = (direction + 1) % 4
        else:
            direction = (direction - 1) % 4

        # shu yo'nalishdagi bitta qadamni length marta olamiz
        dx, dy = MOVES[direction]
        x += dx * length
        y += dy * length

    # ko'cha bo'ylab (Manhattan) masofa
    return abs(x) + abs(y)


def part2(text: str) -> int:
    """Ikkinchi marta bosilgan birinchi nuqtagacha masofa."""
    x, y = 0, 0
    direction = 0
    visited = {(0, 0)}  # bosib o'tilgan nuqtalar to'plami

    for step in text.strip().split(", "):
        turn = step[0]
        length = int(step[1:])
        direction = (direction + (1 if turn == "R" else -1)) % 4
        dx, dy = MOVES[direction]

        for _ in range(length):  # bittadan qadam
            x += dx
            y += dy
            if (x, y) in visited:  # bu yerda avval bo'lganmiz
                return abs(x) + abs(y)
            visited.add((x, y))

    raise ValueError("hech bir nuqta ikki marta bosilmadi")


if __name__ == "__main__":
    for example, expected in [("R4, L2", 6), ("L3, L3, L3", 3), ("R1, R1, R1, R1, R3", 3)]:
        got = part1(example)
        mark = "✅" if got == expected else "❌"
        print(f"{mark} {example!r}: chiqdi {got}, kutilgan {expected}")

    for example, expected in [("R5, R2, R2, R5", 3), ("R10, R4, R3, R9", 7)]:
        got = part2(example)
        mark = "✅" if got == expected else "❌"
        print(f"{mark} 2-qism {example!r}: chiqdi {got}, kutilgan {expected}")

    print("1-qism javobi:", part1(INPUT.read_text()))
    print("2-qism javobi:", part2(INPUT.read_text()))
