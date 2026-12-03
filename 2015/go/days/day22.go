package days

import (
	"container/heap"
	"strconv"
)

type wizard struct{ spent, hp, mana, boss, shield, poison, recharge int }

type wizardQueue []wizard

func (q wizardQueue) Len() int           { return len(q) }
func (q wizardQueue) Less(i, j int) bool { return q[i].spent < q[j].spent }
func (q wizardQueue) Swap(i, j int)      { q[i], q[j] = q[j], q[i] }
func (q *wizardQueue) Push(x any)        { *q = append(*q, x.(wizard)) }
func (q *wizardQueue) Pop() any {
	old := *q
	last := old[len(old)-1]
	*q = old[:len(old)-1]
	return last
}

// tick: har navbat boshida ta'sirlar ishlaydi, zirh qiymatini qaytaradi.
func (w *wizard) tick() int {
	armor := 0
	if w.shield > 0 {
		armor = 7
		w.shield--
	}
	if w.poison > 0 {
		w.boss -= 3
		w.poison--
	}
	if w.recharge > 0 {
		w.mana += 101
		w.recharge--
	}
	return armor
}

// day22Cheapest: Dijkstra, sarflangan mana bo'yicha.
func day22Cheapest(hp, mana, bossHP, bossDamage int, hard bool) int {
	// {narx, zarar, davolash, shield, poison, recharge}
	spells := [][6]int{{53, 4, 0, 0, 0, 0}, {73, 2, 2, 0, 0, 0}, {113, 0, 0, 6, 0, 0},
		{173, 0, 0, 0, 6, 0}, {229, 0, 0, 0, 0, 5}}
	queue := &wizardQueue{{0, hp, mana, bossHP, 0, 0, 0}}
	seen := map[wizard]bool{}
	for queue.Len() > 0 {
		now := heap.Pop(queue).(wizard)
		key := now
		key.spent = 0
		if now.boss <= 0 {
			return now.spent
		}
		if seen[key] {
			continue
		}
		seen[key] = true
		if hard { // qiyin rejim: o'yinchi navbati boshida 1 HP ketadi
			now.hp--
			if now.hp <= 0 {
				continue
			}
		}
		now.tick() // o'yinchi navbati
		if now.boss <= 0 {
			return now.spent
		}
		for _, s := range spells {
			if s[0] > now.mana || (s[3] > 0 && now.shield > 0) || (s[4] > 0 && now.poison > 0) || (s[5] > 0 && now.recharge > 0) {
				continue
			}
			next := now
			next.spent += s[0]
			next.mana -= s[0]
			next.boss -= s[1]
			next.hp += s[2]
			next.shield += s[3]
			next.poison += s[4]
			next.recharge += s[5]
			armor := next.tick() // boss navbati
			if next.boss > 0 {
				next.hp -= max(1, bossDamage-armor)
				if next.hp <= 0 {
					continue
				}
			}
			heap.Push(queue, next)
		}
	}
	return -1
}

func Day22Part1(input string) string {
	boss := numbers(input)
	return strconv.Itoa(day22Cheapest(50, 500, boss[0], boss[1], false))
}

func Day22Part2(input string) string {
	boss := numbers(input)
	return strconv.Itoa(day22Cheapest(50, 500, boss[0], boss[1], true))
}
