"""AoC 2015 - Day 11: Corporate Policy"""

TAQIQLANGAN = set("iol")


def increment(pw: str) -> str:
    """Parolni 26 lik sanoq tizimidagi son kabi bittaga oshiramiz (o'ngdan, 'z' -> 'a' va ko'chirish)."""
    chars = list(pw)
    i = len(chars) - 1
    while i >= 0:
        if chars[i] == "z":
            chars[i] = "a"  # ko'chirish: chapdagi harfga o'tamiz
            i -= 1
        else:
            chars[i] = chr(ord(chars[i]) + 1)
            if chars[i] in TAQIQLANGAN:  # i, o, l hech qachon yaroqli emas - darrov o'tkazib yuboramiz
                chars[i] = chr(ord(chars[i]) + 1)
            break
    return "".join(chars)


def skip_forbidden(pw: str) -> str:
    """Parolda i/o/l bo'lsa, birinchisini oshirib, o'ng tomonini 'a' qilamiz (katta sakrash)."""
    for k, c in enumerate(pw):
        if c in TAQIQLANGAN:
            return pw[:k] + chr(ord(c) + 1) + "a" * (len(pw) - k - 1)
    return pw


def has_straight(pw: str) -> bool:
    # ketma-ket o'suvchi 3 harf: abc, xyz ...
    return any(
        ord(pw[i]) + 1 == ord(pw[i + 1]) and ord(pw[i + 1]) + 1 == ord(pw[i + 2])
        for i in range(len(pw) - 2)
    )


def has_two_pairs(pw: str) -> bool:
    # bir-birini kesmaydigan ikkita turli juftlik: aa ... bb
    pairs = set()
    i = 0
    while i < len(pw) - 1:
        if pw[i] == pw[i + 1]:
            pairs.add(pw[i])
            i += 2  # juftlik ustma-ust tushmasin
        else:
            i += 1
    return len(pairs) >= 2


def is_valid(pw: str) -> bool:
    return has_straight(pw) and not (TAQIQLANGAN & set(pw)) and has_two_pairs(pw)


def next_password(pw: str) -> str:
    pw = skip_forbidden(increment(pw))
    while not is_valid(pw):
        pw = increment(pw)
    return pw


def part1(text: str):
    return next_password(text)


def part2(text: str):
    # 2-qism: 1-qism javobidan keyingi yaroqli parol
    return next_password(next_password(text))
