package day5;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Day5 {
    private final String taskInput;

    public Day5(String input) {
        taskInput = input;
    }

    public void solution() {
        try (BufferedReader br = new BufferedReader(new FileReader(taskInput))) {
            ArrayList<String> data = new ArrayList<>();
            String line;
            while ((line = br.readLine()) != null) {
                data.add(line);
            }
            solution1(data);
            solution2(data);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    static long press(long value, String button) {
        String op = button.substring(1, button.length() - 1);
        if (op.equals("oct")) return Long.parseLong(Long.toOctalString(value));
        if (op.equals("bksp")) return value / 10;
        int arrow = op.indexOf("->");
        if (arrow >= 0) {
            String replaced = Long.toString(value).replace(op.substring(0, arrow), op.substring(arrow + 2));
            return Long.parseLong(replaced);
        }
        if (op.charAt(0) == '*') return Math.multiplyExact(value, Long.parseLong(op.substring(1)));
        if (op.charAt(0) == '/') return value / Long.parseLong(op.substring(1));
        return Long.parseLong(value + op);
    }

    static final long SCREEN_MAX = 9999;

    static Set<Long> reachable(String[] buttons, int presses, long limit) {
        Set<Long> seen = new HashSet<>(Set.of(0L));
        Set<Long> frontier = Set.of(0L);
        for (int i = 0; i < presses && !frontier.isEmpty(); i++) {
            Set<Long> next = new HashSet<>();
            for (long value : frontier) {
                for (String button : buttons) {
                    long result = press(value, button);
                    if (result <= limit && seen.add(result)) next.add(result);
                }
            }
            frontier = next;
        }
        return seen;
    }

    static void solution1(ArrayList<String> data) {
        String[] buttons = String.join(" ", data).trim().split("\\s+");
        long result = reachable(buttons, 3, Long.MAX_VALUE).stream().mapToLong(Long::longValue).sum();
        System.out.println("PART-1:" + result);
    }

    static void solution2(ArrayList<String> data) {
        String[] buttons = String.join(" ", data).trim().split("\\s+");
        long result = reachable(buttons, Integer.MAX_VALUE, SCREEN_MAX).stream().mapToLong(Long::longValue).sum();
        System.out.println("PART-2:" + result);
    }
}
