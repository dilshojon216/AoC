package days

import "testing"

// O'zimiz tuzgan misollar
func TestDay1(t *testing.T) {
	for input, want := range map[string]string{"R4, L2": "6", "L3, L3, L3": "3", "R1, R1, R1, R1, R3": "3"} {
		if got := Day1Part1(input); got != want {
			t.Errorf("Part1(%q) = %s, kutilgan %s", input, got, want)
		}
	}
	for input, want := range map[string]string{"R5, R2, R2, R5": "3", "R10, R4, R3, R9": "7"} {
		if got := Day1Part2(input); got != want {
			t.Errorf("Part2(%q) = %s, kutilgan %s", input, got, want)
		}
	}
}
