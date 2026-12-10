"""2016, 2-kun: Bathroom Security. Python 3."""
from pathlib import Path

INPUT = Path(__file__).resolve().parent.parent / "java" / "src" / "inputs" / "input2.txt"

# harf -> (qator o'zgarishi, ustun o'zgarishi)
STEP = {"U": (-1, 0), "D": (1, 0), "L": (0, -1), "R": (0, 1)}

# panellar rasm ko'rinishida: bo'sh joy (" ") — tugma yo'q
SQUARE = ["123",
          "456",
          "789"]
DIAMOND = ["  1  ",
           " 234 ",
           "56789",
           " ABC ",
           "  D  "]


def press(text: str, pad: list[str]) -> str:
    # 5 tugmasidan boshlaymiz
    row = next(r for r, line in enumerate(pad) if "5" in line)
    col = pad[row].index("5")
    code = ""
    for line in text.split():
        for letter in line:
            dr, dc = STEP[letter]
            new_row, new_col = row + dr, col + dc
            # panel ichida va u yerda tugma bo'lsagina yuramiz, aks holda joyida qolamiz
            if 0 <= new_row < len(pad) and 0 <= new_col < len(pad[new_row]) and pad[new_row][new_col] != " ":
                row, col = new_row, new_col
        # qator tugadi: shu tugmani yozamiz
        code += pad[row][col]
    return code


def part1(text: str) -> str:
    return press(text, SQUARE)


def part2(text: str) -> str:
    return press(text, DIAMOND)


if __name__ == "__main__":
    # o'zimiz tuzgan misol
    example = "RRDD\nLLUUL\nDRDRDR\nUUULD"
    for name, solve, expected in [("1-qism", part1, "9195"), ("2-qism", part2, "D6D6")]:
        got = solve(example)
        mark = "✅" if got == expected else "❌"
        print(f"{mark} {name} misol: chiqdi {got}, kutilgan {expected}")

    print("1-qism javobi:", part1(INPUT.read_text()))
    print("2-qism javobi:", part2(INPUT.read_text()))
