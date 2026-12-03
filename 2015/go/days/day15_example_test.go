package days

import "testing"

func TestDay15Example(t *testing.T) {
	ex := "Butterscotch: capacity -1, durability -2, flavor 6, texture 3, calories 8\nCinnamon: capacity 2, durability 3, flavor -2, texture -1, calories 3"
	if got := Day15Part1(ex); got != "62842880" {
		t.Fatalf("got %s, want 62842880", got)
	}
	if got := Day15Part2(ex); got != "57600000" {
		t.Fatalf("part2: got %s, want 57600000", got)
	}
}
