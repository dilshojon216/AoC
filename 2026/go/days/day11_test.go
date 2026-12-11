package days

import "testing"

func TestDay11Part1(t *testing.T) {
	data := []string{"acc = acc + 10", "acc = 100 - acc if acc > 50", "acc = acc + 7 if acc > 70"}
	if got := Day11Part1(data); got != "-1936" {
		t.Fatalf("Day11Part1 = %s, kutilgan -1936", got)
	}
}

func TestDay11Part2(t *testing.T) {
	data := []string{"acc = 5000 - acc if acc > 2500", "acc = acc + 1 if acc < 2026"}
	if got := Day11Part2(data); got != "4" {
		t.Fatalf("Day11Part2 = %s, kutilgan 4", got)
	}
}
