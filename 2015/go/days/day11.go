package days

import "strings"

// day11Increment parolni 26 lik sanoq tizimidagi son kabi bittaga oshiradi.
func day11Increment(pw []byte) {
	for i := len(pw) - 1; i >= 0; i-- {
		if pw[i] == 'z' {
			pw[i] = 'a' // ko'chirish: chapdagi harfga o'tamiz
			continue
		}
		pw[i]++
		if pw[i] == 'i' || pw[i] == 'o' || pw[i] == 'l' {
			pw[i]++ // taqiqlangan harfni darrov o'tkazib yuboramiz
		}
		return
	}
}

// day11SkipForbidden parolda i/o/l bo'lsa, birinchisini oshirib, o'ng tomonini 'a' qiladi (katta sakrash).
func day11SkipForbidden(pw []byte) {
	k := strings.IndexAny(string(pw), "iol")
	if k < 0 {
		return
	}
	pw[k]++
	for j := k + 1; j < len(pw); j++ {
		pw[j] = 'a'
	}
}

func day11Valid(pw []byte) bool {
	if strings.ContainsAny(string(pw), "iol") {
		return false
	}
	straight := false
	for i := 0; i+2 < len(pw); i++ {
		if pw[i]+1 == pw[i+1] && pw[i+1]+1 == pw[i+2] {
			straight = true
			break
		}
	}
	// bir-birini kesmaydigan ikkita turli juftlik
	pairs := map[byte]bool{}
	for i := 0; i+1 < len(pw); i++ {
		if pw[i] == pw[i+1] {
			pairs[pw[i]] = true
			i++
		}
	}
	return straight && len(pairs) >= 2
}

func day11Next(s string) string {
	pw := []byte(s)
	day11Increment(pw)
	day11SkipForbidden(pw)
	for !day11Valid(pw) {
		day11Increment(pw)
	}
	return string(pw)
}

func Day11Part1(input string) string {
	return day11Next(input)
}

func Day11Part2(input string) string {
	// 2-qism: 1-qism javobidan keyingi yaroqli parol
	return day11Next(day11Next(input))
}
