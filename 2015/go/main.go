package main

import (
	"bufio"
	"fmt"
	"os"
	"path/filepath"
	"runtime"
	"strconv"
	"strings"
	"time"

	"aoc2015/days"
)

type solver func(string) string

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
	13: {days.Day13Part1, days.Day13Part2},
	14: {days.Day14Part1, days.Day14Part2},
	15: {days.Day15Part1, days.Day15Part2},
	16: {days.Day16Part1, days.Day16Part2},
	17: {days.Day17Part1, days.Day17Part2},
	18: {days.Day18Part1, days.Day18Part2},
	19: {days.Day19Part1, days.Day19Part2},
	20: {days.Day20Part1, days.Day20Part2},
	21: {days.Day21Part1, days.Day21Part2},
	22: {days.Day22Part1, days.Day22Part2},
	23: {days.Day23Part1, days.Day23Part2},
	24: {days.Day24Part1, days.Day24Part2},
	25: {days.Day25Part1, days.Day25Part2},
}

func main() {
	fmt.Println("AOC 2015")
	fmt.Println("Select the desired day!")
	fmt.Println("(Just enter an integer between 1-25)")
	raw := ""
	if len(os.Args) > 1 {
		raw = os.Args[1]
	} else {
		raw, _ = bufio.NewReader(os.Stdin).ReadString('\n')
	}
	day, err := strconv.Atoi(strings.TrimSpace(raw))
	if err != nil {
		fmt.Println("Just enter an integer between 1-25")
		return
	}
	s, ok := solvers[day]
	if !ok {
		fmt.Printf("Day %d hali yechilmagan\n", day)
		return
	}
	// Barcha tillar bitta input papkasidan o'qiydi
	_, here, _, _ := runtime.Caller(0)
	path := filepath.Join(filepath.Dir(here), "..", "java", "src", "inputs", fmt.Sprintf("input%d.txt", day))
	data, err := os.ReadFile(path)
	if err != nil {
		fmt.Println(path, "o'qilmadi:", err)
		return
	}
	input := strings.TrimSpace(string(data))
	start := time.Now()
	fmt.Println("Part 1:", s[0](input))
	fmt.Println("Part 2:", s[1](input))
	fmt.Printf("Runtime: %d ms\n", time.Since(start).Milliseconds())
}
