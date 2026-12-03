package day24;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.regex.Pattern;

public class Day24 {
    private final String taskInput;

    public Day24(String input) {
        this.taskInput = input;
    }

    public void solution() {
        try {
            String data = new String(Files.readAllBytes(new File(taskInput).toPath())).trim();
            System.out.println("Part 1: " + solve(data, 3));
            System.out.println("Part 2: " + solve(data, 4));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static int[] numbers(String data) {
        return Pattern.compile("\\d+").matcher(data).results()
                .mapToInt(m -> Integer.parseInt(m.group())).toArray();
    }

    // ishlatilmagan yuklarni target og'irlikdagi groups ta guruhga bo'lish mumkinmi
    static boolean splits(int[] weights, long used, int target, int groups) {
        if (groups == 1) return true; // qolgan yig'indi aynan target
        // birinchi bo'sh yuk qaysidir guruhda bo'lishi shart
        int first = Long.numberOfTrailingZeros(~used);
        return fill(weights, used | (1L << first), first + 1, weights[first], target, groups);
    }

    static boolean fill(int[] weights, long mask, int start, int sum, int target, int groups) {
        if (sum == target) return splits(weights, mask, target, groups - 1);
        for (int i = start; i < weights.length; i++) {
            if ((mask & (1L << i)) == 0 && sum + weights[i] <= target
                    && fill(weights, mask | (1L << i), i + 1, sum + weights[i], target, groups)) {
                return true;
            }
        }
        return false;
    }

    static void pick(int[] weights, int target, int count, int start, int left, int sum, long product, long used, long[] best) {
        if (left == 0) {
            if (sum == target && product < best[0] && splits(weights, used, target, count - 1)) {
                best[0] = product;
            }
            return;
        }
        for (int i = start; i <= weights.length - left; i++) {
            if (sum + weights[i] <= target) {
                pick(weights, target, count, i + 1, left - 1, sum + weights[i], product * weights[i], used | (1L << i), best);
            }
        }
    }

    static long solve(String data, int count) {
        int[] weights = numbers(data);
        int total = 0;
        for (int w : weights) total += w;
        int target = total / count;
        // eng kam yukli guruhdan boshlaymiz
        for (int size = 1; size < weights.length; size++) {
            long[] best = {Long.MAX_VALUE};
            pick(weights, target, count, 0, size, 0, 1, 0, best);
            if (best[0] != Long.MAX_VALUE) return best[0];
        }
        return -1;
    }
}
