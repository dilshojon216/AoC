package days

import "strconv"

// day10LookAndSay: bir xil raqamlar guruhini "soni + raqam" ga almashtiradi.
// []byte bufer ishlatamiz: satrni qayta-qayta qo'shish (s += ...) juda sekin bo'lardi
func day10LookAndSay(digits []byte) []byte {
	out := make([]byte, 0, len(digits)*2)
	for i := 0; i < len(digits); {
		j := i
		for j < len(digits) && digits[j] == digits[i] {
			j++
		}
		out = strconv.AppendInt(out, int64(j-i), 10)
		out = append(out, digits[i])
		i = j
	}
	return out
}

func day10Play(input string, rounds int) string {
	s := []byte(input)
	for r := 0; r < rounds; r++ {
		s = day10LookAndSay(s)
	}
	return strconv.Itoa(len(s))
}

func Day10Part1(input string) string {
	return day10Play(input, 40)
}

func Day10Part2(input string) string {
	return day10Play(input, 50)
}
