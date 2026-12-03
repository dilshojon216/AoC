package days

import (
	"strconv"
)

func day25Code(row, col int) int {
	diagonal := row + col - 1
	index := diagonal*(diagonal-1)/2 + col
	// FIRST * MULT^(index-1) mod MOD, darajani tez ko'tarish bilan
	result, base := 20151125, 252533
	for e := index - 1; e > 0; e >>= 1 {
		if e&1 == 1 {
			result = result * base % 33554393
		}
		base = base * base % 33554393
	}
	return result
}

func Day25Part1(input string) string {
	n := numbers(input)
	return strconv.Itoa(day25Code(n[0], n[1]))
}

func Day25Part2(input string) string {
	return "yo'q (49 yulduz kerak)"
}
