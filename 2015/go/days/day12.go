package days

import (
	"encoding/json"
	"regexp"
	"strconv"
)

func Day12Part1(input string) string {
	// 1-qism: matndagi barcha sonlarni yig'amiz, JSON tuzilishi kerak emas
	sum := 0
	for _, m := range regexp.MustCompile(`-?\d+`).FindAllString(input, -1) {
		n, _ := strconv.Atoi(m)
		sum += n
	}
	return strconv.Itoa(sum)
}

// day12Total JSON daraxtini chuqurlik bo'yicha aylanib, sonlarni yig'adi.
func day12Total(node any) float64 {
	switch v := node.(type) {
	case float64: // encoding/json barcha sonlarni float64 qilib beradi
		return v
	case []any:
		sum := 0.0
		for _, x := range v {
			sum += day12Total(x)
		}
		return sum
	case map[string]any:
		sum := 0.0
		for _, x := range v {
			if x == "red" {
				return 0 // "red" qiymatli obyekt butunlay hisobga olinmaydi
			}
			sum += day12Total(x)
		}
		return sum
	}
	return 0 // satrlar
}

func Day12Part2(input string) string {
	var root any
	if err := json.Unmarshal([]byte(input), &root); err != nil {
		return err.Error()
	}
	return strconv.Itoa(int(day12Total(root)))
}
