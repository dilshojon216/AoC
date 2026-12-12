package days

import "testing"

// O'zim tuzgan kichik sxema: 2 xona, 5x5
var day12Example = []string{
	"Room \"T\":",
	"",
	"TTTAT",
	"TTATA",
	"TTATT",
	"AATTT",
	"TTAAA",
	"",
	"##.##",
	"##.##",
	".....",
	"##.##",
	"##.##",
	"",
	"Room \"A\":",
	"",
	"ATATT",
	"TTAAA",
	"TATAT",
	"TTATT",
	"TTTTA",
	"",
	"##.##",
	"#...#",
	"..#..",
	"#...#",
	"##.##",
}

func TestDay12Part1(t *testing.T) {
	if got := Day12Part1(day12Example); got != "10742186" {
		t.Fatalf("Day12Part1 = %s, kutilgan 10742186", got)
	}
}
