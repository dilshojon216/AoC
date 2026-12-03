package day3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Day3 {

    private final String taskInput;

    public Day3(String input) {
        taskInput = input;
    }

    public void solution() {
        try {
            List<String> banks = Files.readAllLines(Path.of(taskInput)).stream()
                    .map(String::trim)
                    .filter(line -> !line.isEmpty())
                    .toList();
            System.out.println("PART-1:" + total(banks, 2));
            System.out.println("PART-2:" + total(banks, 12));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static long total(List<String> banks, int count) {
        return banks.stream().mapToLong(bank -> largest(bank, count)).sum();
    }

    // Tartibni saqlagan holda `count` ta raqamdan tuzilgan eng katta son (greedy):
    // har o'rin uchun qolganlarga joy qoladigan oraliqdan eng katta, eng chapdagi raqam olinadi.
    static long largest(String bank, int count) {
        long result = 0;
        int from = 0;
        for (int left = count; left > 0; left--) {
            int best = from;
            for (int i = from + 1; i <= bank.length() - left; i++) {
                if (bank.charAt(i) > bank.charAt(best)) best = i;
            }
            result = result * 10 + (bank.charAt(best) - '0');
            from = best + 1;
        }
        return result;
    }
}
