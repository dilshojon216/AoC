package days

import (
	"strconv"
)

func day21Wins(hp, damage, armor, bossHP, bossDamage, bossArmor int) bool {
	mine := max(1, damage-bossArmor)
	his := max(1, bossDamage-armor)
	// nechta zarbada o'ldirishini solishtiramiz (o'yinchi birinchi uradi)
	return (bossHP+mine-1)/mine <= (hp+his-1)/his
}

func Day21Part1(input string) string {
	best, _ := day21Costs(input)
	return strconv.Itoa(best)
}

// day21Costs: eng arzon g'alaba va eng qimmat mag'lubiyat narxi.
func day21Costs(input string) (int, int) {
	boss := numbers(input)
	// {narx, zarar, zirh}
	weapons := [][3]int{{8, 4, 0}, {10, 5, 0}, {25, 6, 0}, {40, 7, 0}, {74, 8, 0}}
	armors := [][3]int{{0, 0, 0}, {13, 0, 1}, {31, 0, 2}, {53, 0, 3}, {75, 0, 4}, {102, 0, 5}}
	// 0-indeks "uzuk yo'q"
	rings := [][3]int{{0, 0, 0}, {25, 1, 0}, {50, 2, 0}, {100, 3, 0}, {20, 0, 1}, {40, 0, 2}, {80, 0, 3}}
	best, worst := -1, -1
	for _, w := range weapons {
		for _, a := range armors {
			for i := range rings {
				for j := range rings {
					// bir xil uzukni ikki marta olib bo'lmaydi
					if i == j && i != 0 {
						continue
					}
					cost := w[0] + a[0] + rings[i][0] + rings[j][0]
					damage := w[1] + a[1] + rings[i][1] + rings[j][1]
					armor := w[2] + a[2] + rings[i][2] + rings[j][2]
					if day21Wins(100, damage, armor, boss[0], boss[1], boss[2]) {
						if best < 0 || cost < best {
							best = cost
						}
					} else {
						worst = max(worst, cost)
					}
				}
			}
		}
	}
	return best, worst
}

// Day21Part2: eng qimmat, lekin baribir yutqazadigan to'plam.
func Day21Part2(input string) string {
	_, worst := day21Costs(input)
	return strconv.Itoa(worst)
}
