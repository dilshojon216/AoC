package days

import (
	"strconv"
	"strings"
)

// day8MemoryLen: qo'shtirnoq ichidagi satr xotirada nechta belgi egallashi
func day8MemoryLen(line string) int {
	body := line[1 : len(line)-1]
	count := 0
	for i := 0; i < len(body); count++ {
		if body[i] == '\\' {
			// \x.. -> 4 belgi, \\ yoki \" -> 2 belgi
			if body[i+1] == 'x' {
				i += 4
			} else {
				i += 2
			}
		} else {
			i++
		}
	}
	return count
}

// day8EncodedLen: " va \ oldiga \ qo'shib, atrofiga yangi "" qo'yilgandagi uzunlik
func day8EncodedLen(line string) int {
	return len(line) + strings.Count(line, `"`) + strings.Count(line, `\`) + 2
}

func Day8Part1(input string) string {
	total := 0
	for _, line := range strings.Split(input, "\n") {
		line = strings.TrimSpace(line)
		total += len(line) - day8MemoryLen(line)
	}
	return strconv.Itoa(total)
}

func Day8Part2(input string) string {
	total := 0
	for _, line := range strings.Split(input, "\n") {
		line = strings.TrimSpace(line)
		total += day8EncodedLen(line) - len(line)
	}
	return strconv.Itoa(total)
}
