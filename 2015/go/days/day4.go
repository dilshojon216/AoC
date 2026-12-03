package days

import (
	"crypto/md5"
	"strconv"
)

// day4Mine — key+n ning MD5 hashi kerakli nollar bilan boshlanadigan eng kichik n
func day4Mine(key string, zeros int, start int) int {
	buf := []byte(key)
	for n := start; ; n++ {
		// Buferni qayta ishlatamiz: faqat son qismini almashtiramiz
		data := strconv.AppendInt(buf[:len(key)], int64(n), 10)
		buf = data
		sum := md5.Sum(data)
		// Har bir bayt = 2 ta hex belgi; baytlarni to'g'ridan-to'g'ri tekshiramiz
		if day4LeadingZeros(sum[:], zeros) {
			return n
		}
	}
}

func day4LeadingZeros(sum []byte, zeros int) bool {
	for i := 0; i < zeros/2; i++ {
		if sum[i] != 0 {
			return false
		}
	}
	// Toq son bo'lsa, keyingi baytning yuqori yarmi ham 0 bo'lishi kerak
	return zeros%2 == 0 || sum[zeros/2]>>4 == 0
}

// Day4Part1 — 5 ta nol bilan boshlangan hash
func Day4Part1(input string) string {
	return strconv.Itoa(day4Mine(input, 5, 0))
}

// Day4Part2 — 6 ta nol; 1-qism javobidan davom etamiz
func Day4Part2(input string) string {
	return strconv.Itoa(day4Mine(input, 6, day4Mine(input, 5, 0)))
}
