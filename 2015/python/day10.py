"""AoC 2015 - Day 10: Elves Look, Elves Say"""


def look_and_say(digits: str) -> str:
    # Bir xil raqamlar guruhini "soni + raqam" ga almashtiramiz.
    # Qismlarni ro'yxatga yig'ib, oxirida bitta join: satrni qayta-qayta qo'shmaymiz
    out = []
    i, n = 0, len(digits)
    while i < n:
        d = digits[i]
        j = i
        while j < n and digits[j] == d:
            j += 1
        out.append(str(j - i))
        out.append(d)
        i = j
    return "".join(out)


def play(text: str, rounds: int) -> int:
    s = text
    for _ in range(rounds):
        s = look_and_say(s)
    return len(s)


def part1(text: str):
    return play(text, 40)


def part2(text: str):
    return play(text, 50)
