package days

import (
	"math"
	"strconv"
	"strings"
)

func atoi(s string) int {
	n, err := strconv.Atoi(s)
	if err != nil {
		panic(err)
	}
	return n
}

// press — ekrandagi value ga bitta tugma bosilgandan keyingi son
func press(value int, button string) int {
	op := strings.Trim(button, "[]")
	switch {
	case op == "oct":
		return atoi(strconv.FormatInt(int64(value), 8))
	case op == "bksp":
		return value / 10
	case strings.Contains(op, "->"):
		from, to, _ := strings.Cut(op, "->")
		return atoi(strings.ReplaceAll(strconv.Itoa(value), from, to))
	case op[0] == '*':
		return value * atoi(op[1:])
	case op[0] == '/':
		return value / atoi(op[1:])
	}
	return atoi(strconv.Itoa(value) + op)
}

// reachable — 0 dan hosil bo'ladigan sonlar yig'indisi
func reachable(lines []string, presses, limit int) string {
	buttons := strings.Fields(strings.Join(lines, " "))
	seen := map[int]bool{0: true}
	frontier, total := []int{0}, 0
	for ; len(frontier) > 0 && presses > 0; presses-- {
		var next []int
		for _, v := range frontier {
			for _, b := range buttons {
				if r := press(v, b); r <= limit && !seen[r] {
					seen[r] = true
					total += r
					next = append(next, r)
				}
			}
		}
		frontier = next
	}
	return strconv.Itoa(total)
}

// Day5Part1 — 3 marta bosish
func Day5Part1(lines []string) string { return reachable(lines, 3, math.MaxInt) }

// Day5Part2 — ekran 4 xonali, bosishlar cheklanmagan
func Day5Part2(lines []string) string { return reachable(lines, math.MaxInt, 9999) }
