import importlib
import sys
import time
from pathlib import Path

# Barcha tillar bitta input papkasidan o'qiydi
INPUTS = Path(__file__).resolve().parent.parent / "java" / "src" / "inputs"


def main() -> None:
    print("AOC 2016")
    print("Select the desired day!")
    print("(Just enter an integer between 1-25)")
    raw = sys.argv[1] if len(sys.argv) > 1 else input()
    try:
        day = int(raw.strip())
    except ValueError:
        print("Just enter an integer between 1-25")
        return
    try:
        module = importlib.import_module(f"day{day}")
    except ModuleNotFoundError:
        print(f"Day {day} hali yechilmagan")
        return

    start = time.perf_counter()
    text = (INPUTS / f"input{day}.txt").read_text().strip()
    print(f"Part 1: {module.part1(text)}")
    print(f"Part 2: {module.part2(text)}")
    print(f"Runtime: {(time.perf_counter() - start) * 1000:.0f} ms")


if __name__ == "__main__":
    main()
