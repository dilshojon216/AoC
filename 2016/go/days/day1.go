package days

import (
	"strconv"
	"strings"
)

type point struct{ x, y int }

// 0=Shimol 1=Sharq 2=Janub 3=G'arb
var moves = [4]point{{0, 1}, {1, 0}, {0, -1}, {-1, 0}}

// parseStep — "R25" ni yangi yo'nalish va uzunlikka aylantiradi
func parseStep(step string, direction int) (int, int) {
	if step[0] == 'R' {
		direction = (direction + 1) % 4
	} else {
		direction = (direction + 3) % 4 // Go'da -1 % 4 = -1, shuning uchun +3
	}
	length, _ := strconv.Atoi(step[1:])
	return direction, length
}

func abs(n int) int {
	if n < 0 {
		return -n
	}
	return n
}

// Day1Part1 — oxirgi nuqtagacha Manhattan masofasi
func Day1Part1(input string) string {
	pos, direction, length := point{}, 0, 0
	for _, step := range strings.Split(input, ", ") {
		direction, length = parseStep(step, direction)
		pos.x += moves[direction].x * length
		pos.y += moves[direction].y * length
	}
	return strconv.Itoa(abs(pos.x) + abs(pos.y))
}

// Day1Part2 — ikki marta bosilgan birinchi nuqtagacha masofa
func Day1Part2(input string) string {
	pos, direction, length := point{}, 0, 0
	visited := map[point]bool{pos: true}
	for _, step := range strings.Split(input, ", ") {
		direction, length = parseStep(step, direction)
		for range length {
			pos.x += moves[direction].x
			pos.y += moves[direction].y
			if visited[pos] {
				return strconv.Itoa(abs(pos.x) + abs(pos.y))
			}
			visited[pos] = true
		}
	}
	return "-1"
}
