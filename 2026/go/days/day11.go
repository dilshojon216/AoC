package days

import (
	"sort"
	"strconv"
	"strings"
)

const d11Start = 2026

// d11Instr — add bo'lsa acc = acc + x, aks holda acc = x - acc; sign: 0, '<' yoki '>'
type d11Instr struct {
	add  bool
	x    int64
	sign byte
	y    int64
}

func d11Parse(data []string) []d11Instr {
	var program []d11Instr
	for _, line := range data {
		w := strings.Fields(line)
		if len(w) == 0 {
			continue
		}
		var in d11Instr
		if w[2] == "acc" {
			in.add = true
			in.x, _ = strconv.ParseInt(w[4], 10, 64)
		} else {
			in.x, _ = strconv.ParseInt(w[2], 10, 64)
		}
		for i, t := range w {
			if t == "if" {
				in.sign = w[i+2][0]
				in.y, _ = strconv.ParseInt(w[i+3], 10, 64)
			}
		}
		program = append(program, in)
	}
	return program
}

func d11Run(program []d11Instr, acc int64) int64 {
	for _, in := range program {
		if in.sign == '<' && !(acc < in.y) || in.sign == '>' && !(acc > in.y) {
			continue
		}
		if in.add {
			acc += in.x
		} else {
			acc = in.x - acc
		}
	}
	return acc
}

func Day11Part1(data []string) string {
	return strconv.FormatInt(d11Run(d11Parse(data), d11Start), 10)
}

const d11Inf int64 = 1_000_000_000_000_000_000

type d11Span struct{ lo, hi int64 }

// d11Merge — kesishgan yoki yonma-yon oraliqlarni birlashtiradi
func d11Merge(spans []d11Span) []d11Span {
	sort.Slice(spans, func(i, j int) bool { return spans[i].lo < spans[j].lo })
	out := make([]d11Span, 0, len(spans))
	for _, s := range spans {
		if n := len(out); n > 0 && s.lo <= out[n-1].hi+1 {
			out[n-1].hi = max(out[n-1].hi, s.hi)
		} else {
			out = append(out, s)
		}
	}
	return out
}

func d11Clip(spans []d11Span, lo, hi int64, out []d11Span) []d11Span {
	for _, s := range spans {
		if a, b := max(s.lo, lo), min(s.hi, hi); a <= b {
			out = append(out, d11Span{a, b})
		}
	}
	return out
}

// d11Preimage — oxiridan boshiga: qaysi boshlang'ich qiymatlar target'ga olib keladi
func d11Preimage(program []d11Instr, target int64) []d11Span {
	spans := []d11Span{{target, target}}
	for i := len(program) - 1; i >= 0; i-- {
		in := program[i]
		moved := make([]d11Span, len(spans))
		for j, s := range spans {
			if in.add {
				moved[j] = d11Span{s.lo - in.x, s.hi - in.x}
			} else {
				moved[j] = d11Span{in.x - s.hi, in.x - s.lo}
			}
		}
		switch in.sign {
		case 0:
			spans = d11Merge(moved)
		case '<':
			next := d11Clip(spans, in.y, d11Inf, nil)
			spans = d11Merge(d11Clip(moved, -d11Inf, in.y-1, next))
		default:
			next := d11Clip(spans, -d11Inf, in.y, nil)
			spans = d11Merge(d11Clip(moved, in.y+1, d11Inf, next))
		}
	}
	return spans
}

func Day11Part2(data []string) string {
	var total int64
	for _, s := range d11Preimage(d11Parse(data), d11Start) {
		total += s.hi - s.lo + 1
	}
	return strconv.FormatInt(total, 10)
}
