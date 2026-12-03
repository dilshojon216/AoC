package day18;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class Day18 {
    private static final int STEPS = 100;

    private final String taskInput;

    public Day18(String input) {
        this.taskInput = input;
    }

    public void solution() {
        try {
            String data = new String(Files.readAllBytes(new File(taskInput).toPath())).trim();
            System.out.println("Part 1: " + countOn(run(parse(data), STEPS, false)));
            System.out.println("Part 2: " + countOn(run(parse(data), STEPS, true)));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static boolean[][] parse(String data) {
        String[] lines = data.split("\n");
        boolean[][] grid = new boolean[lines.length][];
        for (int r = 0; r < lines.length; r++) {
            String line = lines[r].trim();
            grid[r] = new boolean[line.length()];
            for (int c = 0; c < line.length(); c++) grid[r][c] = line.charAt(c) == '#';
        }
        return grid;
    }

    // 8 qo'shnidan nechtasi yoniq; chegaradan tashqaridagilar "o'chiq" hisoblanadi
    static int neighbours(boolean[][] g, int r, int c) {
        int n = 0;
        for (int dr = -1; dr <= 1; dr++)
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) continue;
                int rr = r + dr, cc = c + dc;
                if (rr >= 0 && rr < g.length && cc >= 0 && cc < g[rr].length && g[rr][cc]) n++;
            }
        return n;
    }

    // Hamma chiroq bir vaqtda yangilanadi: eski to'rdan o'qib, yangi to'rga yozamiz
    static boolean[][] step(boolean[][] g) {
        boolean[][] next = new boolean[g.length][];
        for (int r = 0; r < g.length; r++) {
            next[r] = new boolean[g[r].length];
            for (int c = 0; c < g[r].length; c++) {
                int n = neighbours(g, r, c);
                next[r][c] = g[r][c] ? (n == 2 || n == 3) : n == 3;
            }
        }
        return next;
    }

    // 2-qism: to'rt burchakdagi chiroq doim yoniq (boshida ham, har qadamdan keyin ham)
    static void lightCorners(boolean[][] g) {
        int last = g.length - 1;
        g[0][0] = g[0][g[0].length - 1] = g[last][0] = g[last][g[last].length - 1] = true;
    }

    static boolean[][] run(boolean[][] g, int steps, boolean stuckCorners) {
        if (stuckCorners) lightCorners(g);
        for (int i = 0; i < steps; i++) {
            g = step(g);
            if (stuckCorners) lightCorners(g);
        }
        return g;
    }

    static int countOn(boolean[][] g) {
        int on = 0;
        for (boolean[] row : g) for (boolean b : row) if (b) on++;
        return on;
    }
}
