"""AoC 2015 - Day 7: Some Assembly Required"""

MASK = 0xFFFF  # signallar 16 bitli


def parse(text: str) -> dict[str, list[str]]:
    # "x AND y -> d" => circuit["d"] = ["x", "AND", "y"]
    circuit = {}
    for line in text.splitlines():
        expr, dest = line.split(" -> ")
        circuit[dest] = expr.split()
    return circuit


def evaluate(circuit: dict[str, list[str]], wire: str) -> int:
    cache: dict[str, int] = {}

    def value(name: str) -> int:
        # son bo'lsa o'zini qaytaramiz
        if name.isdigit():
            return int(name)
        # avval hisoblangan bo'lsa keshdan olamiz
        if name in cache:
            return cache[name]
        parts = circuit[name]
        if len(parts) == 1:  # oddiy uzatish: "123 -> x" yoki "y -> x"
            result = value(parts[0])
        elif len(parts) == 2:  # NOT x
            result = ~value(parts[1]) & MASK
        else:
            a, op, b = parts
            if op == "AND":
                result = value(a) & value(b)
            elif op == "OR":
                result = value(a) | value(b)
            elif op == "LSHIFT":
                result = (value(a) << value(b)) & MASK
            else:  # RSHIFT
                result = value(a) >> value(b)
        cache[name] = result
        return result

    return value(wire)


def part1(text: str):
    return evaluate(parse(text), "a")


def part2(text: str):
    circuit = parse(text)
    # b simiga 1-qismdagi a qiymatini beramiz va hammasini qayta hisoblaymiz
    circuit["b"] = [str(evaluate(circuit, "a"))]
    return evaluate(circuit, "a")
