package days

import (
	"math"
	"strings"
)

func field(lines []string, row int) string {
	_, value, _ := strings.Cut(lines[row], ":")
	return strings.TrimSpace(value)
}

// extend — N-qadamda N-harfdan boshlab N ta harf teskari tartibda oxiriga qo'shiladi
func extend(seed string, size int) []byte {
	text := []byte(seed)
	for n := 1; len(text) < size; n++ {
		for i := 2*n - 2; i >= n-1; i-- {
			text = append(text, text[i])
		}
	}
	return text
}

// Day8Part1 — parol: berilgan o'rindan berilgan uzunlikdagi bo'lak
func Day8Part1(lines []string) string {
	start := atoi(field(lines, 1)) - 1 // shartda sanoq 1 dan
	end := start + atoi(field(lines, 2))
	return string(extend(field(lines, 0), end)[start:end])
}

const shift = 100_000_000_000_000

// letter — cheksiz satrning p-harfi (sanoq 1 dan), ko'chirilgan joyini orqaga kuzatib
func letter(seed string, p int) byte {
	for p > len(seed) {
		m := p - len(seed)
		n := int((math.Sqrt(float64(8*m+1)) - 1) / 2)
		for n*(n+1)/2 < m {
			n++
		}
		for n*(n-1)/2 >= m {
			n--
		}
		p = 2*n - (m - n*(n-1)/2)
	}
	return seed[p-1]
}

// Day8Part2 — boshlanish o'rni 100 trillionga surilgan parol
func Day8Part2(lines []string) string {
	seed, start := field(lines, 0), atoi(field(lines, 1))+shift
	result := make([]byte, atoi(field(lines, 2)))
	for i := range result {
		result[i] = letter(seed, start+i)
	}
	return string(result)
}
