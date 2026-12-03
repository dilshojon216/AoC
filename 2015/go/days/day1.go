package days

import (
	"strconv"
	"strings"
)

// Day1Part1 — "(" yuqoriga, ")" pastga; oxirgi qavat
func Day1Part1(input string) string {
	floor := strings.Count(input, "(") - strings.Count(input, ")")
	return strconv.Itoa(floor)
}

// Day1Part2 — birinchi marta -1 qavatga tushgan pozitsiya (1 dan)
func Day1Part2(input string) string {
	floor := 0
	for i, ch := range input {
		if ch == '(' {
			floor++
		} else {
			floor--
		}
		if floor == -1 {
			return strconv.Itoa(i + 1)
		}
	}
	return "-1"
}
