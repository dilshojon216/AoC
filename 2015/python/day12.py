"""AoC 2015 - Day 12: JSAbacusFramework.io"""
import json
import re


def part1(text: str):
    # 1-qism: JSON tuzilishi muhim emas, matndagi barcha sonlarni yig'amiz
    return sum(int(n) for n in re.findall(r"-?\d+", text))


def total(node, skip_red: bool) -> int:
    """JSON daraxtini chuqurlik bo'yicha aylanib, sonlarni yig'adi."""
    if isinstance(node, int):
        return node
    if isinstance(node, list):
        return sum(total(x, skip_red) for x in node)
    if isinstance(node, dict):
        # 2-qism: qiymatlaridan biri "red" bo'lgan obyekt butunlay hisobga olinmaydi
        if skip_red and "red" in node.values():
            return 0
        return sum(total(v, skip_red) for v in node.values())
    return 0  # satrlar


def part2(text: str):
    return total(json.loads(text), skip_red=True)
