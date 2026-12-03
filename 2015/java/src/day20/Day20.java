package day20;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class Day20 {
    private final String taskInput;

    public Day20(String input) {
        this.taskInput = input;
    }

    public void solution() {
        try {
            String data = new String(Files.readAllBytes(new File(taskInput).toPath())).trim();
            System.out.println("Part 1: " + part1(Integer.parseInt(data)));
            System.out.println("Part 2: " + part2(Integer.parseInt(data)));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // n-elf n-uyga 10*n beradi, demak javob target/10 dan katta emas
    static int part1(int target) {
        int limit = target / 10 + 1;
        int[] houses = new int[limit + 1];
        // Sieve: har bir elfni o'zi boradigan uylarga yuritamiz
        for (int elf = 1; elf <= limit; elf++) {
            for (int house = elf; house <= limit; house += elf) {
                houses[house] += elf * 10;
            }
        }
        for (int n = 1; n <= limit; n++) {
            if (houses[n] >= target) {
                return n;
            }
        }
        return -1;
    }

    // har bir elf faqat 50 ta uyga boradi va 11*elf sovg'a qoldiradi
    static int part2(int target) {
        int limit = target / 11 + 1;
        int[] houses = new int[limit + 1];
        for (int elf = 1; elf <= limit; elf++) {
            int last = Math.min(elf * 50, limit);
            for (int house = elf; house <= last; house += elf) {
                houses[house] += elf * 11;
            }
        }
        for (int n = 1; n <= limit; n++) {
            if (houses[n] >= target) {
                return n;
            }
        }
        return -1;
    }
}
