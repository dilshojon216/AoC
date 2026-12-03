package days

import (
	"regexp"
	"strconv"
	"strings"
)

type day19Rule struct{ from, to string }

// Qoidalar va molekula (oxirgi qator)
func day19Parse(input string) ([]day19Rule, string) {
	lines := strings.Split(strings.TrimSpace(input), "\n")
	var rules []day19Rule
	for _, line := range lines {
		if from, to, ok := strings.Cut(strings.TrimSpace(line), " => "); ok {
			rules = append(rules, day19Rule{from, to})
		}
	}
	return rules, strings.TrimSpace(lines[len(lines)-1])
}

// Bitta almashtirish bilan hosil bo'ladigan barcha HAR XIL molekulalar
func day19ReplaceOnce(rules []day19Rule, molecule string) map[string]bool {
	result := map[string]bool{}
	for _, r := range rules {
		// from ning har bir uchrashi (ustma-ust tushsa ham) alohida variant
		for i := 0; i+len(r.from) <= len(molecule); i++ {
			if strings.HasPrefix(molecule[i:], r.from) {
				result[molecule[:i]+r.to+molecule[i+len(r.from):]] = true
			}
		}
	}
	return result
}

func Day19Part1(input string) string {
	rules, molecule := day19Parse(input)
	return strconv.Itoa(len(day19ReplaceOnce(rules, molecule)))
}

var day19Atom = regexp.MustCompile(`[A-Z][a-z]?|e`)

type day19Head struct {
	symbol string
	cost   int
}

func day19Relax(cell map[string]int, symbol string, cost int) bool {
	if old, ok := cell[symbol]; ok && old <= cost {
		return false
	}
	cell[symbol] = cost
	return true
}

// CYK: table[i][n] = i dan boshlangan n ta atomni qaysi belgidan, necha qadamda yasash mumkin
func day19MinSteps(rules []day19Rule, molecule string) int {
	binary := map[[2]string][]day19Head{} // A -> B C
	unit := map[string][]string{}         // A -> B (1 qadam)
	for _, r := range rules {
		parts := day19Atom.FindAllString(r.to, -1)
		if len(parts) == 1 {
			unit[parts[0]] = append(unit[parts[0]], r.from)
			continue
		}
		head, cost := r.from, 1
		// Uzun o'ng tomon zanjirga bo'linadi; narx faqat birinchi bo'g'inda
		for len(parts) > 2 {
			rest := strings.Join(parts[1:], "+")
			key := [2]string{parts[0], rest}
			binary[key] = append(binary[key], day19Head{head, cost})
			head, cost, parts = rest, 0, parts[1:]
		}
		key := [2]string{parts[0], parts[1]}
		binary[key] = append(binary[key], day19Head{head, cost})
	}

	tokens := day19Atom.FindAllString(molecule, -1)
	size := len(tokens)
	table := make([][]map[string]int, size)
	for i := range table {
		table[i] = make([]map[string]int, size+1)
	}
	for n := 1; n <= size; n++ {
		for i := 0; i+n <= size; i++ {
			cell := map[string]int{}
			if n == 1 {
				cell[tokens[i]] = 0
			}
			for k := 1; k < n; k++ {
				left, right := table[i][k], table[i+k][n-k]
				if len(left) == 0 || len(right) == 0 {
					continue
				}
				for b, cb := range left {
					for c, cc := range right {
						for _, h := range binary[[2]string{b, c}] {
							day19Relax(cell, h.symbol, cb+cc+h.cost)
						}
					}
				}
			}
			var todo []string
			for s := range cell {
				todo = append(todo, s)
			}
			for len(todo) > 0 {
				b := todo[len(todo)-1]
				todo = todo[:len(todo)-1]
				for _, a := range unit[b] {
					if day19Relax(cell, a, cell[b]+1) {
						todo = append(todo, a)
					}
				}
			}
			table[i][n] = cell
		}
	}
	if steps, ok := table[0][size]["e"]; ok {
		return steps
	}
	return -1
}

func Day19Part2(input string) string {
	rules, molecule := day19Parse(input)
	return strconv.Itoa(day19MinSteps(rules, molecule))
}
