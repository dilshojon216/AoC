"""AoC 2015 - Day 2: I Was Told There Would Be No Math"""


def parse(text: str):
    # Har bir qator: "LxWxH"
    return [tuple(map(int, line.split("x"))) for line in text.splitlines()]


def part1(text: str):
    total = 0
    for l, w, h in parse(text):
        sides = (l * w, w * h, h * l)
        # Quti yuzasi + eng kichik tomon (zaxira qog'oz)
        total += 2 * sum(sides) + min(sides)
    return total


def part2(text: str):
    total = 0
    for l, w, h in parse(text):
        # Eng kichik perimetr (2 * ikki kichik o'lcham) + bant uchun hajm
        a, b, _ = sorted((l, w, h))
        total += 2 * (a + b) + l * w * h
    return total
