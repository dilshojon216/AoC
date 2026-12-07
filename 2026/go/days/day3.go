package days

import (
	"strconv"
	"strings"
)

func parseGrid(lines []string) []string {
	var grid []string
	for _, line := range lines {
		if line = strings.TrimSpace(line); line != "" {
			grid = append(grid, line)
		}
	}
	return grid
}

func hasTree(grid []string, r, c int) bool {
	return r >= 0 && r < len(grid) && c >= 0 && c < len(grid[r]) && grid[r][c] == '#'
}

// Day3Part1 — tomonlari to'rga parallel kvadratlar
func Day3Part1(lines []string) string {
	grid, count := parseGrid(lines), 0
	for r, row := range grid {
		for a := range len(row) {
			for b := a + 1; b < len(row); b++ {
				if row[a] == '#' && row[b] == '#' && hasTree(grid, r+b-a, a) && hasTree(grid, r+b-a, b) {
					count++
				}
			}
		}
	}
	return strconv.Itoa(count)
}

// Day3Part2 — istalgan burilishdagi kvadratlar (vektorni 90° burish)
func Day3Part2(lines []string) string {
	grid := parseGrid(lines)
	var trees []point
	for r, row := range grid {
		for c := range len(row) {
			if row[c] == '#' {
				trees = append(trees, point{r, c})
			}
		}
	}
	found := 0
	for _, p := range trees {
		for _, q := range trees {
			dr, dc := q.x-p.x, q.y-p.y
			if (dr != 0 || dc != 0) && hasTree(grid, q.x+dc, q.y-dr) && hasTree(grid, p.x+dc, p.y-dr) {
				found++
			}
		}
	}
	return strconv.Itoa(found / 4) // har kvadrat 4 marta sanaladi
}
