// Package days — AoC 2026 yechimlari
package days

import (
	"os"
	"path/filepath"
	"runtime"
	"strings"
)

// ReadInput — barcha tillar bitta input papkasidan o'qiydi
func ReadInput(name string) []string {
	_, here, _, _ := runtime.Caller(0)
	data, err := os.ReadFile(filepath.Join(filepath.Dir(here), "..", "..", "java", "src", "inputs", name))
	if err != nil {
		panic(err)
	}
	return strings.Split(strings.TrimRight(strings.ReplaceAll(string(data), "\r", ""), "\n"), "\n")
}

type point struct{ x, y int }
