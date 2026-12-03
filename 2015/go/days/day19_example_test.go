package days

import "testing"

func TestDay19Example(t *testing.T) {
	rules := "H => HO\nH => OH\nO => HH\n\n"
	for molecule, want := range map[string]string{"HOH": "4", "HOHOHO": "7"} {
		if got := Day19Part1(rules + molecule); got != want {
			t.Fatalf("%s: got %s, want %s", molecule, got, want)
		}
	}
	if got := Day19Part1("H => OO\n\nH2O"); got != "1" {
		t.Fatalf("H2O: got %s, want 1", got)
	}
	electron := "e => H\ne => O\n" + rules
	for molecule, want := range map[string]string{"HOH": "3", "HOHOHO": "6"} {
		if got := Day19Part2(electron + molecule); got != want {
			t.Fatalf("part2 %s: got %s, want %s", molecule, got, want)
		}
	}
}
