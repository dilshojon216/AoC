package days

import (
	"strconv"
	"strings"
)

const day18Steps = 100

func day18Parse(input string) [][]bool {
	var grid [][]bool
	for _, line := range strings.Fields(input) {
		row := make([]bool, len(line))
		for c, ch := range line {
			row[c] = ch == '#'
		}
		grid = append(grid, row)
	}
	return grid
}

// 8 qo'shnidan nechtasi yoniq; chegaradan tashqaridagilar "o'chiq" hisoblanadi
func day18Neighbours(g [][]bool, r, c int) int {
	n := 0
	for dr := -1; dr <= 1; dr++ {
		for dc := -1; dc <= 1; dc++ {
			rr, cc := r+dr, c+dc
			if (dr != 0 || dc != 0) && rr >= 0 && rr < len(g) && cc >= 0 && cc < len(g[rr]) && g[rr][cc] {
				n++
			}
		}
	}
	return n
}

// Hamma chiroq bir vaqtda yangilanadi: eski to'rdan o'qib, yangi to'rga yozamiz
func day18Step(g [][]bool) [][]bool {
	next := make([][]bool, len(g))
	for r := range g {
		next[r] = make([]bool, len(g[r]))
		for c := range g[r] {
			n := day18Neighbours(g, r, c)
			next[r][c] = n == 3 || (n == 2 && g[r][c])
		}
	}
	return next
}

func day18CountOn(g [][]bool) int {
	on := 0
	for _, row := range g {
		for _, b := range row {
			if b {
				on++
			}
		}
	}
	return on
}

// 2-qism: to'rt burchakdagi chiroq doim yoniq (boshida ham, har qadamdan keyin ham)
func day18LightCorners(g [][]bool) {
	last := len(g) - 1
	g[0][0], g[0][len(g[0])-1], g[last][0], g[last][len(g[last])-1] = true, true, true, true
}

func day18Run(input string, steps int, stuckCorners bool) int {
	g := day18Parse(input)
	if stuckCorners {
		day18LightCorners(g)
	}
	for i := 0; i < steps; i++ {
		g = day18Step(g)
		if stuckCorners {
			day18LightCorners(g)
		}
	}
	return day18CountOn(g)
}

func Day18Part1(input string) string {
	return strconv.Itoa(day18Run(input, day18Steps, false))
}

func Day18Part2(input string) string {
	return strconv.Itoa(day18Run(input, day18Steps, true))
}
