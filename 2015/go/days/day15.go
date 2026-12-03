package days

import (
	"regexp"
	"strconv"
	"strings"
)

const (
	day15Teaspoons = 100
	day15Calories  = 500
	day15Any       = -1 // kaloriya cheklovi yo'q
)

var day15Num = regexp.MustCompile(`-?\d+`)

// Har bir qator: [capacity, durability, flavor, texture, calories]
func day15Parse(input string) [][5]int {
	var ing [][5]int
	for _, line := range strings.Split(input, "\n") {
		nums := day15Num.FindAllString(line, -1)
		if len(nums) < 5 {
			continue
		}
		var p [5]int
		for k := range p {
			p[k], _ = strconv.Atoi(nums[k])
		}
		ing = append(ing, p)
	}
	return ing
}

// Kaloriyadan boshqa 4 xususiyat yig'indisi (manfiy -> 0) ko'paytmasi
func day15Score(ing [][5]int, amounts []int) int {
	result := 1
	for p := 0; p < 4; p++ {
		total := 0
		for i, a := range amounts {
			total += a * ing[i][p]
		}
		result *= max(0, total)
	}
	return result
}

// i-ingredientdan boshlab qolgan qoshiqlarni barcha usullarda taqsimlash
func day15Best(ing [][5]int, amounts []int, i, left, calories int) int {
	if i == len(ing)-1 {
		amounts[i] = left // oxirgisi qolganini oladi: yig'indi doim 100
		if calories != day15Any && day15Cal(ing, amounts) != calories {
			return 0
		}
		return day15Score(ing, amounts)
	}
	top := 0
	for a := 0; a <= left; a++ {
		amounts[i] = a
		top = max(top, day15Best(ing, amounts, i+1, left-a, calories))
	}
	return top
}

func Day15Part1(input string) string {
	ing := day15Parse(input)
	return strconv.Itoa(day15Best(ing, make([]int, len(ing)), 0, day15Teaspoons, day15Any))
}

func day15Cal(ing [][5]int, amounts []int) int {
	total := 0
	for i, a := range amounts {
		total += a * ing[i][4]
	}
	return total
}

// Faqat kaloriyasi aynan 500 bo'lgan retseptlar hisobga olinadi
func Day15Part2(input string) string {
	ing := day15Parse(input)
	return strconv.Itoa(day15Best(ing, make([]int, len(ing)), 0, day15Teaspoons, day15Calories))
}
