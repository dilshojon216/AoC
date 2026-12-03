"""AoC 2015 - Day 20: Infinite Elves and Infinite Houses"""


def part1(text: str):
    target = int(text)
    # n-elf n-uyga 10*n sovg'a beradi, demak javob target/10 dan katta emas
    limit = target // 10 + 1
    houses = [0] * (limit + 1)
    # Elaklash (sieve): har bir uyning bo'luvchilarini izlash o'rniga
    # har bir elfni o'zi boradigan uylarga yuritamiz
    for elf in range(1, limit + 1):
        gift = elf * 10
        for house in range(elf, limit + 1, elf):
            houses[house] += gift
    return next(n for n in range(1, limit + 1) if houses[n] >= target)


def part2(text: str):
    target = int(text)
    # Endi sovg'a 11*elf, demak javob target/11 dan katta emas
    limit = target // 11 + 1
    houses = [0] * (limit + 1)
    for elf in range(1, limit + 1):
        gift = elf * 11
        # har bir elf faqat birinchi 50 ta uyiga boradi
        for house in range(elf, min(elf * 50, limit) + 1, elf):
            houses[house] += gift
    return next(n for n in range(1, limit + 1) if houses[n] >= target)
