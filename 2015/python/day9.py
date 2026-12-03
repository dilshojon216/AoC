"""AoC 2015 - Day 9: All in a Single Night"""
import re
from itertools import permutations

ROUTE = re.compile(r"(\w+) to (\w+) = (\d+)")


def parse(text: str):
    # Ikki tomonlama masofa lug'ati va shaharlar ro'yxati
    dist = {}
    for a, b, d in ROUTE.findall(text):
        dist[a, b] = dist[b, a] = int(d)
    cities = sorted({a for a, _ in dist})
    return cities, dist


def all_lengths(text: str):
    # Barcha marshrutlar (8! = 40320 ta) uzunligini hisoblaymiz
    cities, dist = parse(text)
    for route in permutations(cities):
        yield sum(dist[a, b] for a, b in zip(route, route[1:]))


def part1(text: str):
    return min(all_lengths(text))


def part2(text: str):
    return max(all_lengths(text))
