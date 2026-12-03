"""AoC 2015 - Day 17: No Such Thing as Too Much"""

EGGNOG = 150


def count(sizes, i: int, left: int) -> int:
    # i-idishdan boshlab "left" litrni aynan to'ldiradigan kombinatsiyalar soni.
    # Har bir idish uchun ikki tanlov: olamiz yoki olmaymiz.
    if left == 0:
        return 1
    if left < 0 or i == len(sizes):
        return 0
    return count(sizes, i + 1, left - sizes[i]) + count(sizes, i + 1, left)


def part1(text: str, total: int = EGGNOG):
    return count(list(map(int, text.split())), 0, total)


def count_by_size(sizes, i: int, left: int, used: int, ways: list) -> None:
    # Xuddi shu qidiruv, lekin ways[k] = aynan k ta idish bilan to'ldirish usullari soni
    if left == 0:
        ways[used] += 1
        return
    if left < 0 or i == len(sizes):
        return
    count_by_size(sizes, i + 1, left - sizes[i], used + 1, ways)
    count_by_size(sizes, i + 1, left, used, ways)


def part2(text: str, total: int = EGGNOG):
    sizes = list(map(int, text.split()))
    ways = [0] * (len(sizes) + 1)
    count_by_size(sizes, 0, total, 0, ways)
    # Eng kam idish soni uchun usullar soni: birinchi noldan farqli qiymat
    return next(w for w in ways if w > 0)
