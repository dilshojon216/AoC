package days

import (
	"regexp"
	"sort"
	"strconv"
)

var day9RouteRe = regexp.MustCompile(`(\w+) to (\w+) = (\d+)`)

// day9Lengths: barcha marshrutlarning uzunliklari ichidan eng qisqa va eng uzunini qaytaradi
func day9Lengths(input string) (int, int) {
	dist := map[[2]string]int{}
	seen := map[string]bool{}
	for _, m := range day9RouteRe.FindAllStringSubmatch(input, -1) {
		d, _ := strconv.Atoi(m[3])
		dist[[2]string{m[1], m[2]}] = d
		dist[[2]string{m[2], m[1]}] = d
		seen[m[1]], seen[m[2]] = true, true
	}
	cities := make([]string, 0, len(seen))
	for c := range seen {
		cities = append(cities, c)
	}
	sort.Strings(cities)

	best, worst := int(^uint(0)>>1), 0
	used := make([]bool, len(cities))
	// Rekursiya: har qadamda hali bormagan shaharni tanlaymiz (permutatsiya)
	var walk func(prev, depth, total int)
	walk = func(prev, depth, total int) {
		if depth == len(cities) {
			best, worst = min(best, total), max(worst, total)
			return
		}
		for i, c := range cities {
			if used[i] {
				continue
			}
			add := 0
			if prev >= 0 {
				add = dist[[2]string{cities[prev], c}]
			}
			used[i] = true
			walk(i, depth+1, total+add)
			used[i] = false
		}
	}
	walk(-1, 0, 0)
	return best, worst
}

func Day9Part1(input string) string {
	best, _ := day9Lengths(input)
	return strconv.Itoa(best)
}

func Day9Part2(input string) string {
	_, worst := day9Lengths(input)
	return strconv.Itoa(worst)
}
