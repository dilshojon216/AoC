package days

import (
	"fmt"
	"regexp"
	"strings"
)

var (
	atRule      = regexp.MustCompile(`^(\w+) is at (-?\d+),(-?\d+)$`)
	offsetRule  = regexp.MustCompile(`^(\w+) is ([+-]\d+),([+-]\d+) from (\w+)$`)
	betweenRule = regexp.MustCompile(`^(\w+) is between (\w+) and (\w+)$`)
)

// Day7Part1 — yangi nuqta chiqmay qolguncha ko'rsatmalarni takror qo'llash
func Day7Part1(lines []string) string {
	type rule struct {
		name   string
		needs  []string
		offset *point
	}
	known := map[string]point{}
	var pending []rule
	for _, line := range lines {
		line = strings.TrimSpace(line)
		if m := atRule.FindStringSubmatch(line); m != nil {
			known[m[1]] = point{atoi(m[2]), atoi(m[3])}
		} else if m := offsetRule.FindStringSubmatch(line); m != nil {
			pending = append(pending, rule{m[1], []string{m[4]}, &point{atoi(m[2]), atoi(m[3])}})
		} else if m := betweenRule.FindStringSubmatch(line); m != nil {
			pending = append(pending, rule{m[1], []string{m[2], m[3]}, nil})
		}
	}
	for changed := true; changed; {
		changed = false
	next:
		for _, r := range pending {
			if _, ok := known[r.name]; ok {
				continue
			}
			for _, n := range r.needs {
				if _, ok := known[n]; !ok {
					continue next
				}
			}
			a := known[r.needs[0]]
			if r.offset != nil {
				known[r.name] = point{a.x + r.offset.x, a.y + r.offset.y}
			} else {
				b := known[r.needs[1]]
				known[r.name] = point{(a.x + b.x) / 2, (a.y + b.y) / 2}
			}
			changed = true
		}
	}
	p := known["SHOVEL"]
	return fmt.Sprintf("%d,%d", p.x, p.y)
}

// modP tub: 1/2 ham aniq. Ko'paytma < 2^63, int64 yetadi.
const modP = 1_000_000_007

func mod(v int) int { return (v%modP + modP) % modP }

// inverse — Fermat: a^(p-2)
func inverse(a int) int {
	result := 1
	for e := modP - 2; e > 0; e >>= 1 {
		if e&1 == 1 {
			result = mod(result * a)
		}
		a = mod(a * a)
	}
	return result
}

type equation struct {
	row   map[string]int
	value [2]int
}

// subtract — e -= factor * other
func (e *equation) subtract(other *equation, factor int) {
	for name, coef := range other.row {
		if next := mod(e.row[name] - factor*coef); next != 0 {
			e.row[name] = next
		} else {
			delete(e.row, name)
		}
	}
	for i := range 2 {
		e.value[i] = mod(e.value[i] - factor*other.value[i])
	}
}

func parseEquation(line string) *equation {
	e := &equation{row: map[string]int{}}
	add := func(name string, coef int) { e.row[name] = mod(e.row[name] + coef) }
	if m := atRule.FindStringSubmatch(line); m != nil {
		add(m[1], 1)
		e.value = [2]int{mod(atoi(m[2])), mod(atoi(m[3]))}
	} else if m := offsetRule.FindStringSubmatch(line); m != nil {
		add(m[1], 1)
		add(m[4], -1)
		e.value = [2]int{mod(atoi(m[2])), mod(atoi(m[3]))}
	} else if m := betweenRule.FindStringSubmatch(line); m != nil {
		add(m[1], 2)
		add(m[2], -1)
		add(m[3], -1)
	} else {
		return nil
	}
	for name, coef := range e.row {
		if coef == 0 {
			delete(e.row, name)
		}
	}
	return e
}

// Day7Part2 — Gauss-Jordan: bir-biriga bog'liq ko'rsatmalarni yechadi
func Day7Part2(lines []string) string {
	pivots := map[string]*equation{}
	for _, line := range lines {
		e := parseEquation(strings.TrimSpace(line))
		if e == nil {
			continue
		}
		var known []string
		for name := range e.row {
			if pivots[name] != nil {
				known = append(known, name)
			}
		}
		for _, name := range known {
			e.subtract(pivots[name], e.row[name])
		}
		if len(e.row) == 0 {
			if e.value != [2]int{} {
				panic("ko'rsatmalar bir-biriga zid")
			}
			continue
		}
		var pivot string
		for name := range e.row {
			pivot = name
			break
		}
		inv := inverse(e.row[pivot])
		for name, coef := range e.row {
			e.row[name] = mod(coef * inv)
		}
		e.value = [2]int{mod(e.value[0] * inv), mod(e.value[1] * inv)}
		for _, other := range pivots {
			if factor, ok := other.row[pivot]; ok {
				other.subtract(e, factor)
			}
		}
		pivots[pivot] = e
	}
	x := pivots["X"]
	if x == nil || len(x.row) != 1 {
		panic("X yagona aniqlanmadi")
	}
	signed := func(v int) int {
		if v > modP/2 {
			return v - modP
		}
		return v
	}
	return fmt.Sprintf("%d,%d", signed(x.value[0]), signed(x.value[1]))
}
