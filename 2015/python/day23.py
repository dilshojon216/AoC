"""AoC 2015 - Day 23: Opening the Turing Lock"""
def run(text: str, a: int = 0) -> dict:
    program = [line.replace(",", "").split() for line in text.strip().splitlines()]
    reg = {"a": a, "b": 0}
    i = 0
    while 0 <= i < len(program):
        op, *args = program[i]
        step = 1
        if op == "hlf":
            reg[args[0]] //= 2
        elif op == "tpl":
            reg[args[0]] *= 3
        elif op == "inc":
            reg[args[0]] += 1
        elif op == "jmp":
            step = int(args[0])
        elif op == "jie" and reg[args[0]] % 2 == 0:
            step = int(args[1])
        elif op == "jio" and reg[args[0]] == 1:  # "one", toq emas!
            step = int(args[1])
        i += step
    return reg


def part1(text: str):
    return run(text)["b"]


def part2(text: str):
    return run(text, a=1)["b"]
