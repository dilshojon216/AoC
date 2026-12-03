"""AoC 2015 - Day 8: Matchsticks"""


def memory_len(line: str) -> int:
    # Qo'shtirnoqlar ichidagi belgilarni bittalab o'qiymiz
    body = line[1:-1]
    i, count = 0, 0
    while i < len(body):
        if body[i] == "\\":
            # \x.. -> 4 belgi, \\ yoki \" -> 2 belgi, xotirada esa bittadan
            i += 4 if body[i + 1] == "x" else 2
        else:
            i += 1
        count += 1
    return count


def encoded_len(line: str) -> int:
    # Har bir " va \ oldiga \ qo'shiladi, atrofiga yangi "" qo'yiladi
    return len(line) + line.count('"') + line.count("\\") + 2


def part1(text: str):
    lines = text.splitlines()
    return sum(len(line) - memory_len(line) for line in lines)


def part2(text: str):
    lines = text.splitlines()
    return sum(encoded_len(line) - len(line) for line in lines)
