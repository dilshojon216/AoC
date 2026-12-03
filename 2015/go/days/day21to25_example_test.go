package days

import "testing"

func TestDay21to25Examples(t *testing.T) {
	if !day21Wins(8, 5, 5, 12, 7, 2) {
		t.Fatal("day21")
	}
	if a, b := day22Cheapest(10, 250, 13, 8, false), day22Cheapest(10, 250, 14, 8, false); a != 226 || b != 641 {
		t.Fatal("day22", a, b)
	}
	if a, _ := day23Run("inc a\njio a, +2\ntpl a\ninc a", 0); a != 2 {
		t.Fatal("day23", a)
	}
	if got := Day24Part1("1 2 3 4 5 7 8 9 10 11"); got != "99" {
		t.Fatal("day24", got)
	}
	if got := Day24Part2("1 2 3 4 5 7 8 9 10 11"); got != "44" {
		t.Fatal("day24 part 2", got)
	}
	for cell, want := range map[[2]int]int{{1, 1}: 20151125, {2, 1}: 31916031, {6, 6}: 27995004, {1, 6}: 33511524, {4, 2}: 32451966} {
		if got := day25Code(cell[0], cell[1]); got != want {
			t.Fatal("day25", cell, got)
		}
	}
}
