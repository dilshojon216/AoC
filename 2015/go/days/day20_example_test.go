package days

import "testing"

func TestDay20Example(t *testing.T) {
	for target, want := range map[string]string{"10": "1", "70": "4", "100": "6", "150": "8"} {
		if got := Day20Part1(target); got != want {
			t.Fatalf("%s: got %s, want %s", target, got, want)
		}
	}
}

func TestDay20Part2Small(t *testing.T) {
	// qo'lda hisoblangan: 6-uy 11*(1+2+3+6)=132, 8-uy 11*(1+2+4+8)=165
	for target, want := range map[string]string{"11": "1", "132": "6", "150": "8"} {
		if got := Day20Part2(target); got != want {
			t.Fatalf("%s: got %s, want %s", target, got, want)
		}
	}
}
