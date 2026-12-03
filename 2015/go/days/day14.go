package days

import (
	"regexp"
	"strconv"
)

const day14RaceSeconds = 2503

var day14Re = regexp.MustCompile(`(\w+) can fly (\d+) km/s for (\d+) seconds, but then must rest for (\d+) seconds\.`)

type day14Reindeer struct {
	name             string
	speed, fly, rest int
}

func day14Parse(input string) []day14Reindeer {
	var herd []day14Reindeer
	for _, m := range day14Re.FindAllStringSubmatch(input, -1) {
		speed, _ := strconv.Atoi(m[2])
		fly, _ := strconv.Atoi(m[3])
		rest, _ := strconv.Atoi(m[4])
		herd = append(herd, day14Reindeer{m[1], speed, fly, rest})
	}
	return herd
}

// t soniyada bosib o'tilgan masofa: to'liq sikllar + oxirgi chala sikldagi uchish
func day14Distance(r day14Reindeer, t int) int {
	cycle := r.fly + r.rest
	return (t/cycle*r.fly + min(t%cycle, r.fly)) * r.speed
}

func day14Best(input string, t int) int {
	best := 0
	for _, r := range day14Parse(input) {
		best = max(best, day14Distance(r, t))
	}
	return best
}

func Day14Part1(input string) string {
	return strconv.Itoa(day14Best(input, day14RaceSeconds))
}

// Har soniya oxirida peshqadam(lar)ga 1 ochko beriladi
func day14Points(input string, t int) int {
	herd := day14Parse(input)
	points := make([]int, len(herd))
	dist := make([]int, len(herd))
	for s := 1; s <= t; s++ {
		lead := 0
		for i, r := range herd {
			dist[i] = day14Distance(r, s)
			lead = max(lead, dist[i])
		}
		for i := range herd {
			if dist[i] == lead {
				points[i]++
			}
		}
	}
	best := 0
	for _, p := range points {
		best = max(best, p)
	}
	return best
}

func Day14Part2(input string) string {
	return strconv.Itoa(day14Points(input, day14RaceSeconds))
}
