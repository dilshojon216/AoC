package days

import (
	"regexp"
	"strconv"
	"strings"
)

// MFCSAM ko'rsatgan natija
var day16Tape = map[string]int{
	"children": 3, "cats": 7, "samoyeds": 2, "pomeranians": 3, "akitas": 0,
	"vizslas": 0, "goldfish": 5, "trees": 3, "cars": 2, "perfumes": 1,
}

var (
	day16Sue  = regexp.MustCompile(`Sue (\d+): (.*)`)
	day16Prop = regexp.MustCompile(`(\w+): (\d+)`)
)

func day16Exact(key string, have int) bool {
	return day16Tape[key] == have
}

// Xotirada yo'q narsalar tekshirilmaydi: faqat ma'lumlari mos kelsa yetarli
func day16Find(input string, ok func(string, int) bool) int {
	for _, line := range strings.Split(input, "\n") {
		m := day16Sue.FindStringSubmatch(line)
		if m == nil {
			continue
		}
		match := true
		for _, p := range day16Prop.FindAllStringSubmatch(m[2], -1) {
			v, _ := strconv.Atoi(p[2])
			if !ok(p[1], v) {
				match = false
				break
			}
		}
		if match {
			n, _ := strconv.Atoi(m[1])
			return n
		}
	}
	return -1
}

func Day16Part1(input string) string {
	return strconv.Itoa(day16Find(input, day16Exact))
}

// cats/trees -> ko'proq, pomeranians/goldfish -> kamroq, qolganlari aynan teng
func day16Ranged(key string, have int) bool {
	switch key {
	case "cats", "trees":
		return have > day16Tape[key]
	case "pomeranians", "goldfish":
		return have < day16Tape[key]
	}
	return day16Exact(key, have)
}

func Day16Part2(input string) string {
	return strconv.Itoa(day16Find(input, day16Ranged))
}
