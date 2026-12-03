package days

import (
	"regexp"
	"strconv"
)

var digits = regexp.MustCompile(`\d+`)

// numbers: matndagi barcha sonlar, tartibi bilan.
func numbers(input string) []int {
	var result []int
	for _, s := range digits.FindAllString(input, -1) {
		n, _ := strconv.Atoi(s)
		result = append(result, n)
	}
	return result
}
