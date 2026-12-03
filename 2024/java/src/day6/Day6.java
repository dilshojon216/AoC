package day6;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Day6 {

    private static final int[][] DIRECTIONS = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}}; // yuqori, o'ng, past, chap

    private final String taskInput;

    public Day6(String input) {
        taskInput = input;
    }

    public void solution() {
        try {
            char[][] grid = parse(Files.readString(Path.of(taskInput)));
            System.out.println("Part1: " + part1(grid));
            System.out.println("Part2: " + part2(grid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static char[][] parse(String data) {
        return data.trim().lines().map(line -> line.trim().toCharArray()).toArray(char[][]::new);
    }

    // Qorovulning yo'li. visited ga bosib o'tilgan kataklar yoziladi.
    // Qaytadi: true — aylanib qoldi (halqa), false — xaritadan chiqib ketdi.
    static boolean walk(char[][] grid, int row, int col, boolean[][] visited) {
        int height = grid.length, width = grid[0].length;
        boolean[] seen = new boolean[height * width * 4]; // (katak, yo'nalish) holatlari
        int direction = 0;
        while (true) {
            int state = (row * width + col) * 4 + direction;
            if (seen[state]) return true;
            seen[state] = true;
            visited[row][col] = true;
            int r = row + DIRECTIONS[direction][0], c = col + DIRECTIONS[direction][1];
            if (r < 0 || r >= height || c < 0 || c >= width) return false;
            if (grid[r][c] == '#') {
                direction = (direction + 1) % 4; // to'siq: o'ngga buriladi
            } else {
                row = r;
                col = c;
            }
        }
    }

    static int[] start(char[][] grid) {
        for (int r = 0; r < grid.length; r++)
            for (int c = 0; c < grid[r].length; c++)
                if (grid[r][c] == '^') return new int[]{r, c};
        throw new IllegalArgumentException("boshlang'ich nuqta (^) topilmadi");
    }

    static boolean[][] path(char[][] grid) {
        int[] s = start(grid);
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        walk(grid, s[0], s[1], visited);
        return visited;
    }

    static int part1(char[][] grid) {
        int count = 0;
        for (boolean[] row : path(grid))
            for (boolean v : row)
                if (v) count++;
        return count;
    }

    // Yangi to'siq faqat asl yo'ldagi katakka qo'yilsa ta'sir qiladi
    static int part2(char[][] grid) {
        int[] s = start(grid);
        boolean[][] original = path(grid);
        int loops = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[r].length; c++) {
                if (!original[r][c] || (r == s[0] && c == s[1])) continue;
                grid[r][c] = '#';
                if (walk(grid, s[0], s[1], new boolean[grid.length][grid[0].length])) loops++;
                grid[r][c] = '.';
            }
        }
        return loops;
    }
}
