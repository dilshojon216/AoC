package day25;

import java.io.File;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.file.Files;
import java.util.regex.Pattern;

public class Day25 {
    private final String taskInput;

    public Day25(String input) {
        this.taskInput = input;
    }

    public void solution() {
        try {
            String data = new String(Files.readAllBytes(new File(taskInput).toPath())).trim();
            System.out.println("Part 1: " + part1(data));
            System.out.println("Part 2: yo'q (49 yulduz kerak)");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static int[] numbers(String data) {
        return Pattern.compile("\\d+").matcher(data).results()
                .mapToInt(m -> Integer.parseInt(m.group())).toArray();
    }

    static long code(int row, int col) {
        long diagonal = row + col - 1;
        long index = diagonal * (diagonal - 1) / 2 + col;
        // FIRST * MULT^(index-1) mod MOD
        BigInteger mod = BigInteger.valueOf(33554393);
        return BigInteger.valueOf(252533).modPow(BigInteger.valueOf(index - 1), mod)
                .multiply(BigInteger.valueOf(20151125)).mod(mod).longValue();
    }

    static long part1(String data) {
        int[] n = numbers(data);
        return code(n[0], n[1]);
    }
}
