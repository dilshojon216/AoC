package days

import "testing"

const day18Example = ".#.#.#\n...##.\n#....#\n..#...\n#.#..#\n####.."

func TestDay18Example(t *testing.T) {
	if got := day18Run(day18Example, 4, false); got != 4 {
		t.Fatalf("got %d, want 4", got)
	}
	if got := day18Run(day18Example, 5, true); got != 17 {
		t.Fatalf("part2: got %d, want 17", got)
	}
}
