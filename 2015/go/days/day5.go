package days

import (
	"strconv"
	"strings"
)

// 1-qism qoidalari: 3 ta unli, ketma-ket ikki bir xil harf, taqiqlangan juftlik yo'q
func isNicePart1(s string) bool {
	vowels := 0
	hasDouble := false
	for i := 0; i < len(s); i++ {
		if strings.IndexByte("aeiou", s[i]) >= 0 {
			vowels++
		}
		if i > 0 && s[i] == s[i-1] {
			hasDouble = true
		}
	}
	for _, bad := range []string{"ab", "cd", "pq", "xy"} {
		if strings.Contains(s, bad) {
			return false
		}
	}
	return vowels >= 3 && hasDouble
}

// 2-qism qoidalari. Go regexp backreference (\1) ni qo'llamaydi,
// shuning uchun ikkala qoidani ham qo'lda tekshiramiz.
func isNicePart2(s string) bool {
	pairTwice := false
	for i := 0; i+1 < len(s) && !pairTwice; i++ {
		// juftlik i+2 dan keyin yana uchrasa, ular ustma-ust emas
		if strings.Contains(s[i+2:], s[i:i+2]) {
			pairTwice = true
		}
	}
	repeatGap := false
	for i := 2; i < len(s); i++ {
		if s[i] == s[i-2] { // x?x
			repeatGap = true
			break
		}
	}
	return pairTwice && repeatGap
}

func countNice(input string, nice func(string) bool) string {
	count := 0
	for _, line := range strings.Split(input, "\n") {
		if nice(line) {
			count++
		}
	}
	return strconv.Itoa(count)
}

func Day5Part1(input string) string {
	return countNice(input, isNicePart1)
}

func Day5Part2(input string) string {
	return countNice(input, isNicePart2)
}
