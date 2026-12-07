package days

import (
	"slices"
	"strconv"
	"strings"
)

type idCount struct{ id, count int }

// countIDs — birinchi uchrash tartibida (Go map tartibsiz, teng holatlar muhim)
func countIDs(lines []string) []idCount {
	index := map[int]int{}
	var counts []idCount
	for _, line := range lines {
		id, err := strconv.Atoi(strings.TrimSpace(line))
		if err != nil {
			continue
		}
		i, ok := index[id]
		if !ok {
			i = len(counts)
			index[id] = i
			counts = append(counts, idCount{id: id})
		}
		counts[i].count++
	}
	return counts
}

func product3(counts []idCount, order func(a, b idCount) int) string {
	slices.SortStableFunc(counts, order)
	result := 1
	for _, c := range counts[:min(3, len(counts))] {
		result *= c.id
	}
	return strconv.Itoa(result)
}

// Day1Part1 — eng ko'p uchraydigan 3 ta ID ko'paytmasi
func Day1Part1(lines []string) string {
	return product3(countIDs(lines), func(a, b idCount) int { return b.count - a.count })
}

// Day1Part2 — eng kam uchraydigan 3 ta ID ko'paytmasi
func Day1Part2(lines []string) string {
	return product3(countIDs(lines), func(a, b idCount) int { return a.count - b.count })
}
