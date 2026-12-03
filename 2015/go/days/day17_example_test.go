package days

import "testing"

func TestDay17Example(t *testing.T) {
	if got := day17Count([]int{20, 15, 10, 5, 5}, 0, 25); got != 4 {
		t.Fatalf("got %d, want 4", got)
	}
	if got := day17MinWays([]int{20, 15, 10, 5, 5}, 25); got != 3 {
		t.Fatalf("part2: got %d, want 3", got)
	}
}
