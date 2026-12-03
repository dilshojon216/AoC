package day23;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class Day23 {
    private final String taskInput;

    public Day23(String input) {
        this.taskInput = input;
    }

    public void solution() {
        try {
            String data = new String(Files.readAllBytes(new File(taskInput).toPath())).trim();
            System.out.println("Part 1: " + part1(data));
            System.out.println("Part 2: " + part2(data));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static long[] run(String data, long a) {
        String[] lines = data.trim().split("\n");
        long[] reg = {a, 0};
        int i = 0;
        while (i >= 0 && i < lines.length) {
            String[] op = lines[i].replace(",", "").trim().split(" ");
            int r = op[1].equals("b") ? 1 : 0;
            int step = 1;
            switch (op[0]) {
                case "hlf" -> reg[r] /= 2;
                case "tpl" -> reg[r] *= 3;
                case "inc" -> reg[r]++;
                case "jmp" -> step = Integer.parseInt(op[1]);
                case "jie" -> { if (reg[r] % 2 == 0) step = Integer.parseInt(op[2]); }
                // "one": registr 1 ga teng bo'lsa
                case "jio" -> { if (reg[r] == 1) step = Integer.parseInt(op[2]); }
                default -> throw new IllegalArgumentException(lines[i]);
            }
            i += step;
        }
        return reg;
    }

    static long part1(String data) {
        return run(data, 0)[1];
    }

    static long part2(String data) {
        return run(data, 1)[1];
    }
}
