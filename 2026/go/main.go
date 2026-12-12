package main

import (
	"fmt"
	"os"
	"strconv"
	"time"

	"aoc2026/days"
)

type solver func([]string) string

var solvers = map[int][2]solver{
	1:  {days.Day1Part1, days.Day1Part2},
	2:  {days.Day2Part1, days.Day2Part2},
	3:  {days.Day3Part1, days.Day3Part2},
	4:  {days.Day4Part1, days.Day4Part2},
	5:  {days.Day5Part1, days.Day5Part2},
	6:  {days.Day6Part1, days.Day6Part2},
	7:  {days.Day7Part1, days.Day7Part2},
	8:  {days.Day8Part1, days.Day8Part2},
	9:  {days.Day9Part1, days.Day9Part2},
	10: {days.Day10Part1, days.Day10Part2},
	11: {days.Day11Part1, days.Day11Part2},
	12: {days.Day12Part1, days.Day12Part2},
}

func main() {
	if len(os.Args) < 2 {
		fmt.Println("Ishlatish: go run . <kun>")
		return
	}
	day, err := strconv.Atoi(os.Args[1])
	s, ok := solvers[day]
	if err != nil || !ok {
		fmt.Println("Bu kun hali yechilmagan:", os.Args[1])
		return
	}
	start := time.Now()
	lines := days.ReadInput(fmt.Sprintf("input%d.txt", day))
	fmt.Println("PART-1:" + s[0](lines))
	fmt.Println("PART-2:" + s[1](lines))
	fmt.Printf("Runtime: %d ms\n", time.Since(start).Milliseconds())
}
