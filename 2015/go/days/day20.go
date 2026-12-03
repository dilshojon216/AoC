package days

import (
	"strconv"
	"strings"
)

// Day20Part1: kamida target ta sovg'a oladigan eng kichik uy raqami.
func Day20Part1(input string) string {
	target, _ := strconv.Atoi(strings.TrimSpace(input))
	// n-elf n-uyga 10*n beradi, demak javob target/10 dan katta emas
	limit := target/10 + 1
	houses := make([]int, limit+1)
	// Sieve: har bir elfni o'zi boradigan uylarga yuritamiz
	for elf := 1; elf <= limit; elf++ {
		for house := elf; house <= limit; house += elf {
			houses[house] += elf * 10
		}
	}
	for n := 1; n <= limit; n++ {
		if houses[n] >= target {
			return strconv.Itoa(n)
		}
	}
	return "-1"
}

// Day20Part2: har bir elf faqat 50 ta uyga boradi va 11*elf sovg'a qoldiradi.
func Day20Part2(input string) string {
	target, _ := strconv.Atoi(strings.TrimSpace(input))
	limit := target/11 + 1
	houses := make([]int, limit+1)
	for elf := 1; elf <= limit; elf++ {
		last := min(elf*50, limit)
		for house := elf; house <= last; house += elf {
			houses[house] += elf * 11
		}
	}
	for n := 1; n <= limit; n++ {
		if houses[n] >= target {
			return strconv.Itoa(n)
		}
	}
	return "-1"
}
