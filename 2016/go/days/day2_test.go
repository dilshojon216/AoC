package days

import "testing"

// O'zimiz tuzgan misol
func TestDay2(t *testing.T) {
	input := "RRDD\nLLUUL\nDRDRDR\nUUULD"
	if got := Day2Part1(input); got != "9195" {
		t.Errorf("Part1 = %s, kutilgan 9195", got)
	}
	if got := Day2Part2(input); got != "D6D6" {
		t.Errorf("Part2 = %s, kutilgan D6D6", got)
	}
}
