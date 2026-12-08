"""AoC 2026 - Day 8: Word Pass"""

from math import isqrt

SHIFT = 100_000_000_000_000  # 2-qism: boshlanish o'rniga qo'shiladi


def parse(data: list[str]) -> tuple[str, int, int]:
    seed, start, length = [line.split(":")[1].strip() for line in data if ":" in line]
    return seed, int(start), int(length)


def extend(seed: str, size: int) -> str:
    """N-qadamda N-harfdan boshlab N ta harf teskari tartibda oxiriga qo'shiladi."""
    text = list(seed)
    n = 1
    while len(text) < size:
        text += text[n - 1 : 2 * n - 1][::-1]
        n += 1
    return "".join(text)


def solution1(data: list[str]) -> str:
    seed, start, length = parse(data)
    begin = start - 1  # shartda sanoq 1 dan
    return extend(seed, begin + length)[begin : begin + length]


def letter(seed: str, p: int) -> str:
    """Cheksiz satrning p-harfi (sanoq 1 dan), satrni qurmasdan."""
    while p > len(seed):
        m = p - len(seed)
        n = (isqrt(8 * m + 1) - 1) // 2
        if n * (n + 1) // 2 < m:
            n += 1  # p aynan n-qadamda qo'shilgan
        k = m - n * (n - 1) // 2  # shu qadamdagi tartib raqami
        p = 2 * n - k  # qaysi o'rindan ko'chirilgan
    return seed[p - 1]


def solution2(data: list[str]) -> str:
    seed, start, length = parse(data)
    return "".join(letter(seed, start + SHIFT + i) for i in range(length))


def solve(data: list[str]) -> None:
    print(f"PART-1:{solution1(data)}")
    print(f"PART-2:{solution2(data)}")
