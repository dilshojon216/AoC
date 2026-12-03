package days

import (
	"strconv"
	"strings"
)

func day23Run(input string, a uint64) (uint64, uint64) {
	var program [][]string
	for _, line := range strings.Split(strings.TrimSpace(input), "\n") {
		program = append(program, strings.Fields(strings.ReplaceAll(line, ",", "")))
	}
	reg := map[string]uint64{"a": a, "b": 0}
	for i := 0; i >= 0 && i < len(program); {
		op := program[i]
		step := 1
		switch op[0] {
		case "hlf":
			reg[op[1]] /= 2
		case "tpl":
			reg[op[1]] *= 3
		case "inc":
			reg[op[1]]++
		case "jmp":
			step, _ = strconv.Atoi(op[1])
		case "jie":
			if reg[op[1]]%2 == 0 {
				step, _ = strconv.Atoi(op[2])
			}
		case "jio": // "one": a == 1 bo'lsa
			if reg[op[1]] == 1 {
				step, _ = strconv.Atoi(op[2])
			}
		}
		i += step
	}
	return reg["a"], reg["b"]
}

func Day23Part1(input string) string {
	_, b := day23Run(input, 0)
	return strconv.FormatUint(b, 10)
}

func Day23Part2(input string) string {
	_, b := day23Run(input, 1)
	return strconv.FormatUint(b, 10)
}
