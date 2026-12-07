package days

import (
	"strconv"
	"strings"
)

const waypoints = "roygbv"

// distance — cur dan keyingi color gacha: 1..6 (xuddi shu rang = to'liq sikl)
func distance(cur, color int) int {
	if d := (color - cur + 6) % 6; d != 0 {
		return d
	}
	return 6
}

// Day2Part1 — berilgan tartibda yurilgan masofa
func Day2Part1(lines []string) string {
	total, cur := 0, 0
	for _, c := range strings.Join(lines, "") {
		if i := strings.IndexRune(waypoints, c); i >= 0 {
			total += distance(cur, i)
			cur = i
		}
	}
	return strconv.Itoa(total)
}

// Day2Part2 — greedy: har qadamda eng uzoq rang
func Day2Part2(lines []string) string {
	var left [6]int
	remaining := 0
	for _, c := range strings.Join(lines, "") {
		if i := strings.IndexRune(waypoints, c); i >= 0 {
			left[i]++
			remaining++
		}
	}
	total, cur := 0, 0
	for ; remaining > 0; remaining-- {
		best := -1
		for i, n := range left {
			if n > 0 && (best < 0 || distance(cur, i) > distance(cur, best)) {
				best = i
			}
		}
		total += distance(cur, best)
		cur = best
		left[best]--
	}
	return strconv.Itoa(total)
}
