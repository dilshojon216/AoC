import importlib
import sys
import time
from pathlib import Path

# Java bilan bir xil input fayllar ishlatiladi
INPUTS = Path(__file__).resolve().parent.parent / "java" / "src" / "inputs"


def main() -> None:
    print("AOC 2026")
    print("Select the desired day!")
    print("(Just enter an integer between 1-12)")
    raw = sys.argv[1] if len(sys.argv) > 1 else input()
    try:
        day = int(raw.strip())
    except ValueError:
        print("Just enter an integer between 1-12")
        return
    if not 1 <= day <= 12:
        print("AoC issues are only for 12 days")
        return

    start = time.perf_counter()
    data = (INPUTS / f"input{day}.txt").read_text().splitlines()
    importlib.import_module(f"day{day}").solve(data)
    print(f"Runtime: {(time.perf_counter() - start) * 1000:.0f} ms")


if __name__ == "__main__":
    main()
