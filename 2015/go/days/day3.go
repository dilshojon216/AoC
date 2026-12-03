package days

import "strconv"

type day3Point struct{ x, y int }

// day3Walk — yo'nalishlar bo'yicha yurib, tashrif buyurilgan uylarni seen ga yozadi
func day3Walk(dirs []byte, seen map[day3Point]bool) {
	p := day3Point{0, 0}
	seen[p] = true
	for _, d := range dirs {
		switch d {
		case '^':
			p.y++
		case 'v':
			p.y--
		case '>':
			p.x++
		case '<':
			p.x--
		}
		seen[p] = true
	}
}

// Day3Part1 — kamida bitta sovg'a olgan uylar soni
func Day3Part1(input string) string {
	seen := map[day3Point]bool{}
	day3Walk([]byte(input), seen)
	return strconv.Itoa(len(seen))
}

// Day3Part2 — juft qadamlar Santaga, toq qadamlar Robo-Santaga
func Day3Part2(input string) string {
	var santa, robo []byte
	for i := 0; i < len(input); i++ {
		if i%2 == 0 {
			santa = append(santa, input[i])
		} else {
			robo = append(robo, input[i])
		}
	}
	seen := map[day3Point]bool{}
	day3Walk(santa, seen)
	day3Walk(robo, seen)
	return strconv.Itoa(len(seen))
}
