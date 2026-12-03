package days

import (
	"strconv"
	"strings"
)

// day2Boxes — har bir "LxWxH" qatorini uchta songa ajratadi
func day2Boxes(input string) [][3]int {
	var boxes [][3]int
	for _, line := range strings.Split(input, "\n") {
		parts := strings.Split(strings.TrimSpace(line), "x")
		if len(parts) != 3 {
			continue
		}
		var b [3]int
		for i, p := range parts {
			b[i], _ = strconv.Atoi(p)
		}
		boxes = append(boxes, b)
	}
	return boxes
}

// Day2Part1 — quti yuzasi + eng kichik tomon
func Day2Part1(input string) string {
	total := 0
	for _, b := range day2Boxes(input) {
		l, w, h := b[0], b[1], b[2]
		lw, wh, hl := l*w, w*h, h*l
		total += 2*(lw+wh+hl) + min(lw, wh, hl)
	}
	return strconv.Itoa(total)
}

// Day2Part2 — eng kichik perimetr (2 * ikki kichik o'lcham) + bant uchun hajm
func Day2Part2(input string) string {
	total := 0
	for _, b := range day2Boxes(input) {
		l, w, h := b[0], b[1], b[2]
		total += 2*(l+w+h-max(l, w, h)) + l*w*h
	}
	return strconv.Itoa(total)
}
