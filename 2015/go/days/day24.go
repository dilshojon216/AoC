package days

import "strconv"

// day24Splits: ishlatilmagan yuklarni target og'irlikdagi groups ta guruhga bo'lish mumkinmi.
func day24Splits(weights []int, used uint64, target, groups int) bool {
	if groups == 1 {
		return true // qolgan yig'indi aynan target
	}
	// birinchi bo'sh yuk qaysidir guruhda bo'lishi shart
	first := 0
	for used&(1<<first) != 0 {
		first++
	}
	var fill func(start, sum int, mask uint64) bool
	fill = func(start, sum int, mask uint64) bool {
		if sum == target {
			return day24Splits(weights, mask, target, groups-1)
		}
		for i := start; i < len(weights); i++ {
			if mask&(1<<i) == 0 && sum+weights[i] <= target && fill(i+1, sum+weights[i], mask|1<<i) {
				return true
			}
		}
		return false
	}
	return fill(first+1, weights[first], used|1<<first)
}

func day24Solve(input string, count int) string {
	weights := numbers(input)
	total := 0
	for _, w := range weights {
		total += w
	}
	target := total / count
	// eng kam yukli guruhdan boshlaymiz
	for size := 1; size < len(weights); size++ {
		var best uint64
		var pick func(start, left, sum int, product, used uint64)
		pick = func(start, left, sum int, product, used uint64) {
			if left == 0 {
				if sum == target && (best == 0 || product < best) && day24Splits(weights, used, target, count-1) {
					best = product
				}
				return
			}
			for i := start; i <= len(weights)-left; i++ {
				if sum+weights[i] <= target {
					pick(i+1, left-1, sum+weights[i], product*uint64(weights[i]), used|1<<i)
				}
			}
		}
		pick(0, size, 0, 1, 0)
		if best != 0 {
			return strconv.FormatUint(best, 10)
		}
	}
	return "-1"
}

func Day24Part1(input string) string { return day24Solve(input, 3) }

func Day24Part2(input string) string { return day24Solve(input, 4) }
