package days

import (
	"strconv"
	"strings"
)

// fits — har bir i % p guruhida ko'pi bilan bitta xil ma'lum rang
func fits(code string, p int) bool {
	seen := make([]byte, p)
	for i := range len(code) {
		c := code[i]
		if c == '?' {
			continue
		}
		if seen[i%p] != 0 && seen[i%p] != c {
			return false
		}
		seen[i%p] = c
	}
	return true
}

func shortestPeriod(code string) int {
	for p := 1; p < len(code); p++ {
		if fits(code, p) {
			return p
		}
	}
	return len(code)
}

// Day4Part1 — har qator davrlari yig'indisi
func Day4Part1(lines []string) string {
	total := 0
	for _, line := range parseGrid(lines) {
		total += shortestPeriod(line)
	}
	return strconv.Itoa(total)
}

// Day4Part2 — hamma qatorlar bitta uzun satr
func Day4Part2(lines []string) string {
	return strconv.Itoa(shortestPeriod(strings.Join(parseGrid(lines), "")))
}
