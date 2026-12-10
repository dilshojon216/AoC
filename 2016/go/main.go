package main

import (
	"fmt"
	"os"
	"path/filepath"
	"runtime"
	"strconv"
	"strings"
	"time"

	"aoc2016/days"
)

type solver func(string) string

var solvers = map[int][2]solver{
	1: {days.Day1Part1, days.Day1Part2},
	2: {days.Day2Part1, days.Day2Part2},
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
