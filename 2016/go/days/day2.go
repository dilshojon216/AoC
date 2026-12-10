package days

import "strings"

// panellar rasm ko'rinishida: bo'sh joy (' ') — tugma yo'q
var (
	squarePad  = []string{"123", "456", "789"}
	diamondPad = []string{"  1  ", " 234 ", "56789", " ABC ", "  D  "}
)

// press — har bir qator oxirida turgan tugmani yig'adi
func press(input string, pad []string) string {
	// 5 tugmasidan boshlaymiz
	row := 0
	for !strings.Contains(pad[row], "5") {
		row++
	}
	col := strings.IndexByte(pad[row], '5')
	var code strings.Builder
	for _, line := range strings.Fields(input) {
		for _, letter := range line {
			r, c := row, col
			switch letter {
			case 'U':
				r--
			case 'D':
				r++
			case 'L':
				c--
			case 'R':
				c++
			}
			// panel ichida va u yerda tugma bo'lsagina yuramiz, aks holda joyida qolamiz
			if r >= 0 && r < len(pad) && c >= 0 && c < len(pad[r]) && pad[r][c] != ' ' {
				row, col = r, c
			}
		}
		// qator tugadi: shu tugmani yozamiz
		code.WriteByte(pad[row][col])
	}
	return code.String()
}

func Day2Part1(input string) string { return press(input, squarePad) }

func Day2Part2(input string) string { return press(input, diamondPad) }
