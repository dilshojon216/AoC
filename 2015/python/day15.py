"""AoC 2015 - Day 15: Science for Hungry People"""
import re

TEASPOONS = 100
TARGET_CALORIES = 500


def parse(text: str):
    # Har bir qator: (capacity, durability, flavor, texture, calories)
    return [tuple(map(int, re.findall(r"-?\d+", line))) for line in text.splitlines() if line.strip()]


def splits(n: int, total: int):
    """total qoshiqni n ta ingredientga barcha usullarda taqsimlash."""
    if n == 1:
        yield (total,)
        return
    for a in range(total + 1):
        for rest in splits(n - 1, total - a):
            yield (a,) + rest


def score(ingredients, amounts) -> int:
    # Kaloriyadan boshqa 4 xususiyat yig'indisi (manfiy -> 0) ko'paytmasi
    result = 1
    for p in range(4):
        result *= max(0, sum(a * ing[p] for a, ing in zip(amounts, ingredients)))
    return result


def part1(text: str):
    ing = parse(text)
    return max(score(ing, amounts) for amounts in splits(len(ing), TEASPOONS))


def calories(ingredients, amounts) -> int:
    return sum(a * ing[4] for a, ing in zip(amounts, ingredients))


def part2(text: str):
    # Faqat kaloriyasi aynan 500 bo'lgan retseptlar hisobga olinadi
    ing = parse(text)
    return max(score(ing, amounts) for amounts in splits(len(ing), TEASPOONS)
               if calories(ing, amounts) == TARGET_CALORIES)
