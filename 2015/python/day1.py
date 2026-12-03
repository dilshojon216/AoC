"""AoC 2015 - Day 1: Not Quite Lisp"""


def part1(text: str):
    # "(" bir qavat yuqoriga, ")" bir qavat pastga
    return text.count("(") - text.count(")")


def part2(text: str):
    floor = 0
    for i, ch in enumerate(text, start=1):
        floor += 1 if ch == "(" else -1
        # Birinchi marta yerto'laga (-1) tushgan pozitsiya (1 dan boshlab sanaladi)
        if floor == -1:
            return i
    return -1
