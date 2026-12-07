package days

import (
	"fmt"
	"math"
	"strconv"
	"strings"
)

type graph map[int]map[int]bool

// parseGraph — `a-b,c` ulanishlari ikki tomonlama
func parseGraph(lines []string) graph {
	g := graph{}
	link := func(a, b int) {
		if g[a] == nil {
			g[a] = map[int]bool{}
		}
		g[a][b] = true
	}
	for _, line := range parseGrid(lines) {
		light, others, _ := strings.Cut(line, "-")
		for _, other := range strings.Split(others, ",") {
			link(atoi(light), atoi(other))
			link(atoi(other), atoi(light))
		}
	}
	return g
}

func distances(g graph, start int) map[int]int {
	dist := map[int]int{start: 0}
	queue := []int{start}
	for head := 0; head < len(queue); head++ {
		for next := range g[queue[head]] {
			if _, ok := dist[next]; !ok {
				dist[next] = dist[queue[head]] + 1
				queue = append(queue, next)
			}
		}
	}
	return dist
}

func corners(g graph) []int {
	var out []int
	for light, links := range g {
		if len(links) == 2 {
			out = append(out, light)
		}
	}
	return out
}

func side(g graph) int { return int(math.Round(math.Sqrt(float64(len(g))))) }

// Day6Part1 — markaz to'rt burchakdan ham side-1 qadam narida
func Day6Part1(lines []string) string {
	g := parseGraph(lines)
	var fromCorner []map[int]int
	for _, c := range corners(g) {
		fromCorner = append(fromCorner, distances(g, c))
	}
next:
	for light := range g {
		for _, d := range fromCorner {
			if d[light] != side(g)-1 {
				continue next
			}
		}
		return strconv.Itoa(light)
	}
	return "-1"
}

// embed — yonma-yon ikki burchakdan masofa bo'yicha koordinatalar
func embed(g graph) map[int]point {
	n, all := side(g), corners(g)
	a := distances(g, all[0])
	var b map[int]int
	for _, c := range all {
		if a[c] == n-1 {
			b = distances(g, c)
			break
		}
	}
	pos := map[int]point{}
	for light := range g {
		pos[light] = point{(a[light] - b[light] + n - 1) / 2, (a[light] + b[light] - (n - 1)) / 2}
	}
	return pos
}

// Day6Part2 — uchta tayanch bo'yicha setkani burish.
// Tayanchlar shart matnidan, shuning uchun git'ga kirmaydigan faylda.
func Day6Part2(lines []string) string {
	rows := ReadInput("input6_anchors.txt")
	var ids [3]int
	var t [3]point
	for i := range 3 {
		f := strings.Fields(rows[i])
		ids[i], t[i] = atoi(f[0]), point{atoi(f[1]), atoi(f[2])}
	}
	target := atoi(strings.TrimSpace(rows[3]))
	pos := embed(parseGraph(lines))
	minus := func(p, q point) point { return point{p.x - q.x, p.y - q.y} }
	d1, d2 := minus(pos[ids[1]], pos[ids[0]]), minus(pos[ids[2]], pos[ids[0]])
	e1, e2 := minus(t[1], t[0]), minus(t[2], t[0])
	det := d1.x*d2.y - d1.y*d2.x
	r := minus(pos[target], pos[ids[0]])
	solve := func(base, a, b int) int {
		// qator (a, b) ni det * (D teskarisi) ga ko'paytiramiz
		total := (a*d2.y-b*d1.y)*r.x + (b*d1.x-a*d2.x)*r.y
		if total%det != 0 {
			panic("aylantirish butun koordinata bermadi")
		}
		return base + total/det
	}
	return fmt.Sprintf("%d,%d", solve(t[0].x, e1.x, e2.x), solve(t[0].y, e1.y, e2.y))
}
