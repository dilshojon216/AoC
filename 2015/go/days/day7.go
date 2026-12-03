package days

import (
	"strconv"
	"strings"
)

// circuit: sim nomi => uni hosil qiladigan ifoda bo'laklari
type circuit map[string][]string

func parseCircuit(input string) circuit {
	c := circuit{}
	for _, line := range strings.Split(input, "\n") {
		expr, dest, _ := strings.Cut(line, " -> ")
		c[dest] = strings.Fields(expr)
	}
	return c
}

// eval simni rekursiv hisoblaydi, natijalar cache da saqlanadi.
// uint16 turi 16 bitli maskani o'zi bajaradi.
func (c circuit) eval(name string, cache map[string]uint16) uint16 {
	if n, err := strconv.Atoi(name); err == nil {
		return uint16(n)
	}
	if v, ok := cache[name]; ok {
		return v
	}
	p := c[name]
	var result uint16
	switch len(p) {
	case 1: // oddiy uzatish
		result = c.eval(p[0], cache)
	case 2: // NOT x
		result = ^c.eval(p[1], cache)
	default:
		a, b := c.eval(p[0], cache), c.eval(p[2], cache)
		switch p[1] {
		case "AND":
			result = a & b
		case "OR":
			result = a | b
		case "LSHIFT":
			result = a << b
		case "RSHIFT":
			result = a >> b
		}
	}
	cache[name] = result
	return result
}

func Day7Part1(input string) string {
	c := parseCircuit(input)
	return strconv.Itoa(int(c.eval("a", map[string]uint16{})))
}

func Day7Part2(input string) string {
	c := parseCircuit(input)
	a := c.eval("a", map[string]uint16{})
	// b ga 1-qism javobini beramiz, keshni tozalab qayta hisoblaymiz
	c["b"] = []string{strconv.Itoa(int(a))}
	return strconv.Itoa(int(c.eval("a", map[string]uint16{})))
}
