package days

import (
	"math/bits"
	"strconv"
	"strings"
)

// yo'nalishlar: 0=yuqori, 1=past, 2=chap, 3=o'ng; qarama-qarshisi = i ^ 1
var (
	dr = [4]int{-1, 1, 0, 0}
	dc = [4]int{0, 0, -1, 1}
)

const shapes = "|-F7LJ"

// har bir shaklning ulanish bitlari (U=1, D=2, L=4, R=8) va bosib chiqarish vaqti
var (
	shapeMask = [6]int{3, 12, 10, 6, 9, 5}
	shapeCost = [6]int{2, 3, 5, 7, 11, 13}
)

func linkMask(ch byte) int {
	if k := strings.IndexByte(shapes, ch); k >= 0 {
		return shapeMask[k]
	}
	return 0
}

// traceFits — shakl qo'shnilar bilan ziddiyatga kirmaydimi?
func traceFits(grid [][]byte, r, c, mask int) bool {
	for d := 0; d < 4; d++ {
		nr, nc := r+dr[d], c+dc[d]
		near := byte('#') // chetdan tashqari = to'siq
		if nr >= 0 && nr < len(grid) && nc >= 0 && nc < len(grid[0]) {
			near = grid[nr][nc]
		}
		nearLinks := linkMask(near)&(1<<(d^1)) != 0
		if mask&(1<<d) != 0 {
			// chetga yoki to'siqqa ulanib bo'lmaydi; ma'lum qo'shni ham bizga ulanishi kerak
			if near == '#' || (near != '.' && !nearLinks) {
				return false
			}
		} else if nearLinks {
			// qo'shni bizga ulanyapti, lekin biz unga ulanmaymiz
			return false
		}
	}
	return true
}

// deduce — faqat bitta shaklga to'g'ri keladigan '.' katakchalarni to'ldiradi
func deduce(lines []string) [][]byte {
	var grid [][]byte
	for _, line := range lines {
		if line != "" {
			grid = append(grid, []byte(line))
		}
	}
	queued := make([][]bool, len(grid))
	var queue []point
	for r, row := range grid {
		queued[r] = make([]bool, len(row))
		for c, ch := range row {
			if ch == '.' {
				queue = append(queue, point{r, c})
				queued[r][c] = true
			}
		}
	}
	for head := 0; head < len(queue); head++ {
		r, c := queue[head].x, queue[head].y
		queued[r][c] = false
		if grid[r][c] != '.' {
			continue
		}
		found, count := 0, 0
		for k := range shapes {
			if traceFits(grid, r, c, shapeMask[k]) {
				found = k
				count++
			}
		}
		if count != 1 {
			continue
		}
		grid[r][c] = shapes[found]
		// bu katak o'zgardi: noaniq qo'shnilar yangi ma'lumot oladi
		for d := 0; d < 4; d++ {
			nr, nc := r+dr[d], c+dc[d]
			if nr >= 0 && nr < len(grid) && nc >= 0 && nc < len(grid[0]) && grid[nr][nc] == '.' && !queued[nr][nc] {
				queued[nr][nc] = true
				queue = append(queue, point{nr, nc})
			}
		}
	}
	return grid
}

func printTime(grid [][]byte) int {
	total := 0
	for r, row := range grid {
		for c, ch := range row {
			// holat koeffitsiyenti: 1 + qator + 1000 * ustun
			if k := strings.IndexByte(shapes, ch); k >= 0 {
				total += shapeCost[k] * (1 + r + 1000*c)
			}
		}
	}
	return total
}

// Day9Part1 — aniq deduksiya qilish mumkin bo'lgan simlarning bosib chiqarish vaqti
func Day9Part1(lines []string) string {
	return strconv.Itoa(printTime(deduce(lines)))
}

// --- 2-qism: barcha simlar bitta yopiq halqa bo'lishi kerak ---
// Katak holati: ruxsat etilgan ulanishlar to'plami. Ulanish — 4 bitli son
// (1=yuqori, 2=past, 4=chap, 8=o'ng); to'plam esa 16 bitli son (m-bit = m ruxsat).
var (
	withLink    = [4]int{0xAAAA, 0xCCCC, 0xF0F0, 0xFF00} // d tomonga ulanadiganlar
	withoutLink = [4]int{0x5555, 0x3333, 0x0F0F, 0x00FF} // d tomonga ulanmaydiganlar
)

const everyShape = 1<<3 | 1<<12 | 1<<10 | 1<<6 | 1<<9 | 1<<5

func findRoot(parent []int, x int) int {
	for parent[x] != x {
		parent[x] = parent[parent[x]]
		x = parent[x]
	}
	return x
}

// repairedTime — ikki uchi yonma-yon turgan yo'lni ulab bo'lmaydi: bu halqani barcha
// kataklar kirmay yopadi. Atrofdagi to'siq qatlami tufayli chekka alohida tekshirilmaydi.
func repairedTime(lines []string) int {
	var rows []string
	for _, line := range lines {
		if line != "" {
			rows = append(rows, line)
		}
	}
	stride := len(rows[0]) + 2
	off := [4]int{-stride, stride, -1, 1} // yuqori, past, chap, o'ng; qarama-qarshisi = d ^ 1
	dom := make([]int, (len(rows)+2)*stride)
	for i := range dom {
		dom[i] = 1 // faqat "hech qayoqqa ulanmaydi" (to'siq)
	}
	var cells []int
	for r, row := range rows {
		for c := range row {
			if row[c] == '#' {
				continue
			}
			i := (r+1)*stride + c + 1
			if row[c] == '.' {
				dom[i] = everyShape
			} else {
				dom[i] = 1 << shapeMask[strings.IndexByte(shapes, row[c])]
			}
			cells = append(cells, i)
		}
	}
	forced := func(i, d int) bool { return dom[i]&withoutLink[d] == 0 }

	queued := make([]bool, len(dom))
	queue := append([]int(nil), cells...)
	for _, i := range cells {
		queued[i] = true
	}
	// agree — qo'shnilar bilan kelishmaydigan holatlarni olib tashlaydi (to'xtaguncha)
	agree := func() {
		for head := 0; head < len(queue); head++ {
			i := queue[head]
			queued[i] = false
			next := dom[i]
			for d := 0; d < 4; d++ {
				near, ok := dom[i+off[d]], 0
				if near&withLink[d^1] != 0 {
					ok |= withLink[d]
				}
				if near&withoutLink[d^1] != 0 {
					ok |= withoutLink[d]
				}
				next &= ok
			}
			if next == 0 {
				panic("ziddiyat: halqa yo'q")
			}
			if next != dom[i] {
				dom[i] = next
				for _, o := range off {
					if j := i + o; dom[j] != 1 && !queued[j] {
						queued[j] = true
						queue = append(queue, j)
					}
				}
			}
		}
		queue = queue[:0]
	}

	parent := make([]int, len(dom))
	size := make([]int, len(dom))
	for {
		agree()
		// aniq ulanishlardan yo'llar (komponentalar) yig'iladi
		for i := range parent {
			parent[i], size[i] = i, 1
		}
		for _, i := range cells {
			for _, d := range [2]int{1, 3} { // past va o'ng: har bir ulanish bir marta
				if !forced(i, d) {
					continue
				}
				a, b := findRoot(parent, i), findRoot(parent, i+off[d])
				if a != b {
					parent[a] = b
					size[b] += size[a]
				} else if size[a] != len(cells) {
					panic("ziddiyat: barcha katakni qamramagan halqa")
				}
			}
		}
		ends := map[int][]int{}
		for _, i := range cells {
			links := 0
			for d := 0; d < 4; d++ {
				if forced(i, d) {
					links++
				}
			}
			if links == 1 {
				root := findRoot(parent, i)
				ends[root] = append(ends[root], i)
			}
		}
		for root, e := range ends {
			if len(e) != 2 || size[root] >= len(cells) {
				continue
			}
			first := e[0]
			for d := 0; d < 4; d++ {
				if first+off[d] == e[1] && !forced(first, d) && dom[first]&withLink[d] != 0 {
					dom[first] &= withoutLink[d] // uchlarni ulamaymiz
					for _, o := range off {
						if j := first + o; dom[j] != 1 && !queued[j] {
							queued[j] = true
							queue = append(queue, j)
						}
					}
				}
			}
		}
		if len(queue) == 0 {
			break
		}
	}

	total := 0
	for _, i := range cells {
		if dom[i]&(dom[i]-1) != 0 {
			panic("yechim bir qiymatli emas")
		}
		link := bits.TrailingZeros(uint(dom[i]))
		for k, m := range shapeMask {
			// holat koeffitsiyenti: 1 + qator + 1000 * ustun
			if m == link {
				total += shapeCost[k] * (1 + (i/stride - 1) + 1000*(i%stride-1))
			}
		}
	}
	return total
}

// Day9Part2 — barcha simlar bitta yopiq halqa bo'lgandagi bosib chiqarish vaqti
func Day9Part2(lines []string) string {
	return strconv.Itoa(repairedTime(lines))
}
