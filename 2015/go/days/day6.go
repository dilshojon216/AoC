package days

import (
	"fmt"
	"strconv"
	"strings"
)

type lightCmd struct {
	action         string
	x1, y1, x2, y2 int
}

// "turn on 0,0 through 999,999" => {turn on, 0, 0, 999, 999}
func parseLights(input string) []lightCmd {
	var cmds []lightCmd
	for _, line := range strings.Split(input, "\n") {
		var c lightCmd
		rest := line
		for _, a := range []string{"turn on", "turn off", "toggle"} {
			if strings.HasPrefix(line, a) {
				c.action = a
				rest = strings.TrimPrefix(line, a+" ")
				break
			}
		}
		fmt.Sscanf(rest, "%d,%d through %d,%d", &c.x1, &c.y1, &c.x2, &c.y2)
		cmds = append(cmds, c)
	}
	return cmds
}

// applyLights har bir buyruq to'rtburchagidagi chiroqlarga f ni qo'llaydi
func applyLights(input string, f func(action string, v int) int) int {
	grid := make([]int, 1000*1000)
	for _, c := range parseLights(input) {
		for x := c.x1; x <= c.x2; x++ {
			for y := c.y1; y <= c.y2; y++ {
				i := x*1000 + y
				grid[i] = f(c.action, grid[i])
			}
		}
	}
	sum := 0
	for _, v := range grid {
		sum += v
	}
	return sum
}

func Day6Part1(input string) string {
	// yoqilgan chiroqlar soni
	return strconv.Itoa(applyLights(input, func(action string, v int) int {
		switch action {
		case "turn on":
			return 1
		case "turn off":
			return 0
		}
		return 1 - v // toggle
	}))
}

func Day6Part2(input string) string {
	// umumiy yorqinlik
	return strconv.Itoa(applyLights(input, func(action string, v int) int {
		switch action {
		case "turn on":
			return v + 1
		case "turn off":
			return max(0, v-1)
		}
		return v + 2 // toggle
	}))
}
