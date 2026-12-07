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

        # TODO 1: turn ga qarab direction ni yangilang (0..3 dan chiqib ketmasin)

        # TODO 2: MOVES[direction] va length yordamida x, y ni yangilang

    # TODO 3: startgacha masofani qaytaring
    return 0


if __name__ == "__main__":
    for example, expected in [("R4, L2", 6), ("L3, L3, L3", 3), ("R1, R1, R1, R1, R3", 3)]:
        got = part1(example)
        mark = "✅" if got == expected else "❌"
        print(f"{mark} {example!r}: chiqdi {got}, kutilgan {expected}")

    print("Sizning javobingiz:", part1(INPUT.read_text()))
