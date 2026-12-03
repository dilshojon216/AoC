package days

import (
	"regexp"
	"sort"
	"strconv"
	"strings"
)

var day13Line = regexp.MustCompile(`(\w+) would (gain|lose) (\d+) happiness units by sitting next to (\w+)\.`)

func day13Parse(input string) (map[[2]string]int, []string) {
	happy := map[[2]string]int{}
	seen := map[string]bool{}
	for _, line := range strings.Split(input, "\n") {
		m := day13Line.FindStringSubmatch(strings.TrimSpace(line))
		if m == nil {
			continue
		}
		n, _ := strconv.Atoi(m[3])
		if m[2] == "lose" {
			n = -n
		}
		happy[[2]string{m[1], m[4]}] = n
		seen[m[1]] = true
	}
	guests := make([]string, 0, len(seen))
	for g := range seen {
		guests = append(guests, g)
	}
	sort.Strings(guests)
	return happy, guests
}

// day13Best doira stol: birinchi mehmon joyida, qolganlarini almashtirib (backtracking) aylantiramiz.
func day13Best(happy map[[2]string]int, guests []string) int {
	best := -1 << 31
	var permute func(k int)
	permute = func(k int) {
		if k == len(guests) {
			score := 0
			for i, a := range guests {
				b := guests[(i+1)%len(guests)]
				score += happy[[2]string{a, b}] + happy[[2]string{b, a}] // yo'q kalit -> 0
			}
			best = max(best, score)
			return
		}
		for i := k; i < len(guests); i++ {
			guests[k], guests[i] = guests[i], guests[k]
			permute(k + 1)
			guests[k], guests[i] = guests[i], guests[k] // orqaga qaytarish
		}
	}
	permute(1)
	return best
}

func Day13Part1(input string) string {
	happy, guests := day13Parse(input)
	return strconv.Itoa(day13Best(happy, guests))
}

func Day13Part2(input string) string {
	// 2-qism: "Me" qo'shiladi, u bilan baxt hammaga 0
	happy, guests := day13Parse(input)
	return strconv.Itoa(day13Best(happy, append(guests, "Me")))
}
