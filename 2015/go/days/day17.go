package days

import (
	"strconv"
	"strings"
)

const day17Eggnog = 150

func day17Parse(input string) []int {
	var sizes []int
	for _, f := range strings.Fields(input) {
		n, _ := strconv.Atoi(f)
		sizes = append(sizes, n)
	}
	return sizes
}

// i-idishdan boshlab "left" litrni aynan to'ldiradigan kombinatsiyalar soni.
// Har bir idish uchun ikki tanlov: olamiz yoki olmaymiz.
func day17Count(sizes []int, i, left int) int {
	if left == 0 {
		return 1
	}
	if left < 0 || i == len(sizes) {
		return 0
	}
	return day17Count(sizes, i+1, left-sizes[i]) + day17Count(sizes, i+1, left)
}

func Day17Part1(input string) string {
	return strconv.Itoa(day17Count(day17Parse(input), 0, day17Eggnog))
}

// Xuddi shu qidiruv, lekin ways[k] = aynan k ta idish bilan to'ldirish usullari soni
func day17CountBySize(sizes []int, i, left, used int, ways []int) {
	if left == 0 {
		ways[used]++
		return
	}
	if left < 0 || i == len(sizes) {
		return
	}
	day17CountBySize(sizes, i+1, left-sizes[i], used+1, ways)
	day17CountBySize(sizes, i+1, left, used, ways)
}

// Eng kam idish soni uchun usullar soni: birinchi noldan farqli qiymat
func day17MinWays(sizes []int, total int) int {
	ways := make([]int, len(sizes)+1)
	day17CountBySize(sizes, 0, total, 0, ways)
	for _, w := range ways {
		if w > 0 {
			return w
		}
	}
	return 0
}

func Day17Part2(input string) string {
	return strconv.Itoa(day17MinWays(day17Parse(input), day17Eggnog))
}
