package days

import "testing"

func TestDay14Example(t *testing.T) {
	ex := "Comet can fly 14 km/s for 10 seconds, but then must rest for 127 seconds.\nDancer can fly 16 km/s for 11 seconds, but then must rest for 162 seconds."
	if got := day14Best(ex, 1000); got != 1120 {
		t.Fatalf("got %d, want 1120", got)
	}
	if got := day14Points(ex, 1000); got != 689 {
		t.Fatalf("points: got %d, want 689", got)
	}
}
