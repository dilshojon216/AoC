"""Python yechimlarini shartdagi misollarda tekshiradi (puzzle input kerak emas)."""
import importlib.util
import unittest
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]


def load(year: int, day: int):
    spec = importlib.util.spec_from_file_location(f"y{year}d{day}", ROOT / str(year) / "python" / f"day{day}.py")
    module = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(module)
    return module


class Examples2015(unittest.TestCase):
    def test_day14(self):
        text = ("Comet can fly 14 km/s for 10 seconds, but then must rest for 127 seconds.\n"
                "Dancer can fly 16 km/s for 11 seconds, but then must rest for 162 seconds.")
        day = load(2015, 14)
        self.assertEqual(day.part1(text, 1000), 1120)
        self.assertEqual(day.part2(text, 1000), 689)

    def test_day15(self):
        text = ("Butterscotch: capacity -1, durability -2, flavor 6, texture 3, calories 8\n"
                "Cinnamon: capacity 2, durability 3, flavor -2, texture -1, calories 3")
        day = load(2015, 15)
        self.assertEqual(day.part1(text), 62842880)
        self.assertEqual(day.part2(text), 57600000)

    def test_day17(self):
        day = load(2015, 17)
        self.assertEqual(day.part1("20 15 10 5 5", 25), 4)
        self.assertEqual(day.part2("20 15 10 5 5", 25), 3)

    def test_day18(self):
        text = ".#.#.#\n...##.\n#....#\n..#...\n#.#..#\n####.."
        day = load(2015, 18)
        self.assertEqual(day.part1(text, 4), 4)
        self.assertEqual(day.part2(text, 5), 17)

    def test_day19(self):
        rules = "e => H\ne => O\nH => HO\nH => OH\nO => HH\n\n"
        day = load(2015, 19)
        self.assertEqual(day.part2(rules + "HOH"), 3)
        self.assertEqual(day.part2(rules + "HOHOHO"), 6)


class Examples2026(unittest.TestCase):
    def test_day2(self):
        day = load(2026, 2)
        self.assertEqual(day.solution1(["gyrbo"]), 19)
        self.assertEqual(day.solution2(["ggoorr"]), 31)

    def test_day3(self):
        grid = ["#.###", ".##.#", "##.##", ".#.#.", ".##.#"]
        day = load(2026, 3)
        self.assertEqual(day.solution1(grid), 1)
        self.assertEqual(day.solution2(grid), 5)

    def test_day9(self):
        board = ["..-.F.", "..7||.", "...J||", "..--.|", ".----J"]
        day = load(2026, 9)
        self.assertEqual(day.solution1(board), 374404)
        self.assertEqual(day.solution2(board), 392482)

    def test_day10(self):
        # o'zimiz tuzgan misol: bir yo'lakda ikki robot va alohida bitta robot
        data = ["#######", "#@.@SS#", "#######", "", "#####", "#@.S#", "#####"]
        day = load(2026, 10)
        self.assertEqual(day.solution1(data), 5 * 2)
        self.assertEqual(day.solution2(data), 3 * 2)

    def test_day11(self):
        # o'zimiz tuzgan kichik dasturlar
        day = load(2026, 11)
        self.assertEqual(day.solution1(["acc = acc + 10", "acc = 100 - acc if acc > 50", "acc = acc + 7 if acc > 70"]), -1936)
        # 2026 ga olib keladiganlar: 2025, 2026, 2974, 2975
        self.assertEqual(day.solution2(["acc = 5000 - acc if acc > 2500", "acc = acc + 1 if acc < 2026"]), 4)

    def test_day12(self):
        # o'zim tuzgan kichik sxema: 2 xona, 5x5
        data = [
            "Room \"T\":",
            "",
            "TTTAT",
            "TTATA",
            "TTATT",
            "AATTT",
            "TTAAA",
            "",
            "##.##",
            "##.##",
            ".....",
            "##.##",
            "##.##",
            "",
            "Room \"A\":",
            "",
            "ATATT",
            "TTAAA",
            "TATAT",
            "TTATT",
            "TTTTA",
            "",
            "##.##",
            "#...#",
            "..#..",
            "#...#",
            "##.##",
        ]
        self.assertEqual(load(2026, 12).solution1(data), 10742186)


if __name__ == "__main__":
    unittest.main()
