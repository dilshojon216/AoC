package days

import (
	"container/heap"
	"strconv"
	"strings"
)

const (
	d12Start      = 'T'
	d12Expansions = 8
	d12Inf        = int64(1) << 60
)

// eshik tartibi: yuqori, pastki, chap, o'ng. d12Step — {dr, dc, qarshi eshik}
var d12Step = [4][3]int{{-1, 0, 1}, {1, 0, 0}, {0, -1, 3}, {0, 1, 2}}

type d12Room struct {
	names []string
	plan  []string
}

func d12Parse(data []string) map[byte]d12Room {
	rooms := map[byte]d12Room{}
	for i := 0; i < len(data); {
		line := strings.TrimSpace(data[i])
		if !strings.HasPrefix(line, "Room") {
			i++
			continue
		}
		name := line[strings.Index(line, `"`)+1]
		i += 2
		var names, plan []string
		for ; i < len(data) && strings.TrimSpace(data[i]) != ""; i++ {
			names = append(names, strings.TrimSpace(data[i]))
		}
		i++
		for ; i < len(data) && strings.TrimSpace(data[i]) != ""; i++ {
			plan = append(plan, strings.TrimSpace(data[i]))
		}
		rooms[name] = d12Room{names, plan}
	}
	return rooms
}

// d12Doors — har bir devordagi yagona ochiq katak: yuqori, pastki, chap, o'ng
func d12Doors(plan []string) [4][2]int {
	n := len(plan)
	left, right := 0, 0
	for r := 0; r < n; r++ {
		if plan[r][0] == '.' {
			left = r
		}
		if plan[r][n-1] == '.' {
			right = r
		}
	}
	return [4][2]int{{0, strings.IndexByte(plan[0], '.')}, {n - 1, strings.IndexByte(plan[n-1], '.')}, {left, 0}, {right, n - 1}}
}

// d12Leaf — oddiy xonada 4 ta eshik orasidagi eng qisqa yo'l (BFS)
func d12Leaf(plan []string) [4][4]int64 {
	n := len(plan)
	doors := d12Doors(plan)
	var matrix [4][4]int64
	for a := 0; a < 4; a++ {
		dist := make([]int, n*n)
		for i := range dist {
			dist[i] = -1
		}
		start := doors[a][0]*n + doors[a][1]
		dist[start] = 0
		queue := []int{start}
		for len(queue) > 0 {
			cur := queue[0]
			queue = queue[1:]
			r, c := cur/n, cur%n
			for _, d := range [4][2]int{{1, 0}, {-1, 0}, {0, 1}, {0, -1}} {
				nr, nc := r+d[0], c+d[1]
				if nr >= 0 && nr < n && nc >= 0 && nc < n && plan[nr][nc] == '.' && dist[nr*n+nc] < 0 {
					dist[nr*n+nc] = dist[cur] + 1
					queue = append(queue, nr*n+nc)
				}
			}
		}
		for b := 0; b < 4; b++ {
			if d := dist[doors[b][0]*n+doors[b][1]]; d >= 0 {
				matrix[a][b] = int64(d)
			} else {
				matrix[a][b] = d12Inf
			}
		}
	}
	return matrix
}

type d12Item struct {
	dist int64
	node int
}
type d12Heap []d12Item

func (h d12Heap) Len() int            { return len(h) }
func (h d12Heap) Less(i, j int) bool  { return h[i].dist < h[j].dist }
func (h d12Heap) Swap(i, j int)       { h[i], h[j] = h[j], h[i] }
func (h *d12Heap) Push(x interface{}) { *h = append(*h, x.(d12Item)) }
func (h *d12Heap) Pop() interface{} {
	old := *h
	item := old[len(old)-1]
	*h = old[:len(old)-1]
	return item
}

// d12Compose — jadvaldagi har bir nom o'rniga uning matritsasi qo'yiladi: tugunlar (katak, eshik);
// katak ichida matritsa, qo'shni kataklar orasida 1 qadam. Natija: markaziy 4 eshik orasidagi masofalar
func d12Compose(names []string, matrices map[byte][4][4]int64) [4][4]int64 {
	n := len(names)
	mid := n / 2
	ports := [4]int{mid, (n-1)*n + mid, mid * n, mid*n + n - 1}
	var result [4][4]int64
	for s := 0; s < 4; s++ {
		dist := make([]int64, n*n*4)
		for i := range dist {
			dist[i] = d12Inf
		}
		source := ports[s]*4 + s
		dist[source] = 0
		h := &d12Heap{{0, source}}
		for h.Len() > 0 {
			top := heap.Pop(h).(d12Item)
			if top.dist > dist[top.node] {
				continue
			}
			cell, door := top.node/4, top.node%4
			i, j := cell/n, cell%n
			matrix := matrices[names[i][j]]
			for other := 0; other < 4; other++ {
				if other != door && matrix[door][other] < d12Inf {
					if nd := top.dist + matrix[door][other]; nd < dist[cell*4+other] {
						dist[cell*4+other] = nd
						heap.Push(h, d12Item{nd, cell*4 + other})
					}
				}
			}
			ni, nj := i+d12Step[door][0], j+d12Step[door][1]
			if ni >= 0 && ni < n && nj >= 0 && nj < n {
				next := (ni*n+nj)*4 + d12Step[door][2]
				if top.dist+1 < dist[next] {
					dist[next] = top.dist + 1
					heap.Push(h, d12Item{top.dist + 1, next})
				}
			}
		}
		for t := 0; t < 4; t++ {
			result[s][t] = dist[ports[t]*4+t]
		}
	}
	return result
}

func Day12Part1(data []string) string {
	rooms := d12Parse(data)
	matrices := map[byte][4][4]int64{}
	for name, room := range rooms {
		matrices[name] = d12Leaf(room.plan)
	}
	for level := 0; level <= d12Expansions; level++ {
		next := map[byte][4][4]int64{}
		for name, room := range rooms {
			next[name] = d12Compose(room.names, matrices)
		}
		matrices = next
	}
	return strconv.FormatInt(matrices[d12Start][2][3], 10)
}

func Day12Part2(data []string) string {
	// 12-kunda 2-qism yo'q (yakuniy kun)
	return "0"
}
