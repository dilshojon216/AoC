package days

import (
	"math/bits"
	"strconv"
	"strings"
)

const d10Far = 1_000_000_000

// d10Regions — bo'sh qatorlar bilan ajratilgan hududlar
func d10Regions(data []string) [][]string {
	var result [][]string
	var block []string
	for _, line := range append(data, "") {
		if strings.TrimSpace(line) != "" {
			block = append(block, line)
		} else if len(block) > 0 {
			result = append(result, block)
			block = nil
		}
	}
	return result
}

// d10Distances — BFS: robotdan har bir katakkacha qadamlar (# — kristall)
func d10Distances(grid []string, width, start int) []int {
	dist := make([]int, len(grid)*width)
	for i := range dist {
		dist[i] = d10Far
	}
	dist[start] = 0
	queue := []int{start}
	steps := [4]int{-width, width, -1, 1}
	for len(queue) > 0 {
		cur := queue[0]
		queue = queue[1:]
		for _, s := range steps {
			next := cur + s
			if grid[next/width][next%width] != '#' && dist[next] == d10Far {
				dist[next] = dist[cur] + 1
				queue = append(queue, next)
			}
		}
	}
	return dist
}

// d10FewestMoves — har bir robotni alohida panohga: eng arzon juftlash (bitmask DP)
func d10FewestMoves(grid []string) int {
	width := len(grid[0])
	var robots, shelters []int
	for r, row := range grid {
		for c := 0; c < len(row); c++ {
			switch row[c] {
			case '@':
				robots = append(robots, r*width+c)
			case 'S':
				shelters = append(shelters, r*width+c)
			}
		}
	}
	n := len(shelters)
	cost := make([][]int, len(robots))
	for i, robot := range robots {
		dist := d10Distances(grid, width, robot)
		cost[i] = make([]int, n)
		for j, s := range shelters {
			cost[i][j] = dist[s]
		}
	}
	best := make([]int, 1<<n)
	for i := range best {
		best[i] = d10Far
	}
	best[0] = 0
	answer := d10Far
	for mask := range best {
		if best[mask] == d10Far {
			continue
		}
		i := bits.OnesCount(uint(mask))
		if i == len(robots) {
			answer = min(answer, best[mask])
			continue
		}
		for j := 0; j < n; j++ {
			if mask>>j&1 == 0 {
				best[mask|1<<j] = min(best[mask|1<<j], best[mask]+cost[i][j])
			}
		}
	}
	return answer
}

func Day10Part1(data []string) string {
	result := int64(1)
	for _, grid := range d10Regions(data) {
		result *= int64(d10FewestMoves(grid))
	}
	return strconv.FormatInt(result, 10)
}

// ---------- 2-qism: umumiy buyruq (broadcast) ----------

// d10Room — bo'lma: katak -> 4 yo'nalishdagi keyingi katak (devor bo'lsa joyida qoladi)
type d10Room struct {
	moves   [4][]int
	shelter []bool
	start   int
}

func d10MakeRoom(grid []string, width, robot int) d10Room {
	dist := d10Distances(grid, width, robot)
	index := make([]int, len(dist))
	var cells []int
	for i, d := range dist {
		if d < d10Far {
			index[i] = len(cells)
			cells = append(cells, i)
		}
	}
	steps := [4]int{-width, width, -1, 1}
	room := d10Room{shelter: make([]bool, len(cells)), start: index[robot]}
	for d := range room.moves {
		room.moves[d] = make([]int, len(cells))
	}
	for i, cell := range cells {
		room.shelter[i] = grid[cell/width][cell%width] == 'S'
		for d, s := range steps {
			if next := cell + s; dist[next] < d10Far {
				room.moves[d][i] = index[next]
			} else {
				room.moves[d][i] = i
			}
		}
	}
	return room
}

// d10PairDistance — ikki robot birga: ikkalasi panohda bo'lguncha eng kam buyruq (orqaga BFS)
func d10PairDistance(a, b d10Room) []int {
	na, nb := len(a.shelter), len(b.shelter)
	var fromA, fromB [4][][]int
	for d := 0; d < 4; d++ {
		fromA[d] = make([][]int, na)
		fromB[d] = make([][]int, nb)
		for x := 0; x < na; x++ {
			fromA[d][a.moves[d][x]] = append(fromA[d][a.moves[d][x]], x)
		}
		for y := 0; y < nb; y++ {
			fromB[d][b.moves[d][y]] = append(fromB[d][b.moves[d][y]], y)
		}
	}
	dist := make([]int, na*nb)
	var queue []int
	for i := range dist {
		dist[i] = -1
		if a.shelter[i/nb] && b.shelter[i%nb] {
			dist[i] = 0
			queue = append(queue, i)
		}
	}
	for head := 0; head < len(queue); head++ {
		state := queue[head]
		x, y := state/nb, state%nb
		for d := 0; d < 4; d++ {
			for _, px := range fromA[d][x] {
				for _, py := range fromB[d][y] {
					if prev := px*nb + py; dist[prev] < 0 {
						dist[prev] = dist[state] + 1
						queue = append(queue, prev)
					}
				}
			}
		}
	}
	return dist
}

// d10BroadcastMoves — A*: baho = juftliklar masofasining eng kattasi; f bo'yicha chelaklar
func d10BroadcastMoves(grid []string) int {
	width := len(grid[0])
	var rooms []d10Room
	for r, row := range grid {
		for c := 0; c < len(row); c++ {
			if row[c] == '@' {
				rooms = append(rooms, d10MakeRoom(grid, width, r*width+c))
			}
		}
	}
	k := len(rooms)
	var pairs [][2]int
	for i := 0; i < k; i++ {
		for j := i + 1; j < k; j++ {
			pairs = append(pairs, [2]int{i, j})
		}
	}
	if len(pairs) == 0 {
		pairs = append(pairs, [2]int{0, 0})
	}
	tables := make([][]int, len(pairs))
	for t, p := range pairs {
		tables[t] = d10PairDistance(rooms[p[0]], rooms[p[1]])
	}
	radix := make([]uint64, k)
	mul := uint64(1)
	for i, room := range rooms {
		radix[i] = mul
		mul *= uint64(len(room.shelter))
	}
	estimate := func(st []int) int {
		best := 0
		for t, p := range pairs {
			best = max(best, tables[t][st[p[0]]*len(rooms[p[1]].shelter)+st[p[1]]])
		}
		return best
	}
	state, next := make([]int, k), make([]int, k)
	var startKey uint64
	for i, room := range rooms {
		state[i] = room.start
		startKey += uint64(room.start) * radix[i]
	}
	cost := map[uint64]int{startKey: 0}
	f := estimate(state)
	buckets := make([][]uint64, f+1)
	buckets[f] = append(buckets[f], startKey)
	for {
		for len(buckets[f]) == 0 {
			f++
		}
		key := buckets[f][len(buckets[f])-1]
		buckets[f] = buckets[f][:len(buckets[f])-1]
		for i, room := range rooms {
			state[i] = int(key / radix[i] % uint64(len(room.shelter)))
		}
		g, h := cost[key], estimate(state)
		if g+h != f {
			continue // eskirgan yozuv
		}
		if h == 0 {
			return g
		}
		for d := 0; d < 4; d++ {
			var nextKey uint64
			for i, room := range rooms {
				next[i] = room.moves[d][state[i]]
				nextKey += uint64(next[i]) * radix[i]
			}
			if old, ok := cost[nextKey]; !ok || g+1 < old {
				cost[nextKey] = g + 1
				nf := g + 1 + estimate(next)
				for len(buckets) <= nf {
					buckets = append(buckets, nil)
				}
				buckets[nf] = append(buckets[nf], nextKey)
			}
		}
	}
}

func Day10Part2(data []string) string {
	result := int64(1)
	for _, grid := range d10Regions(data) {
		result *= int64(d10BroadcastMoves(grid))
	}
	return strconv.FormatInt(result, 10)
}
