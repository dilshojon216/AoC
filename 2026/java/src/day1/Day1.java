package day1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class Day1 {
    private final String taskInput;

    public Day1(String input) {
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

    // Har bir ID necha marta uchrashini sanaymiz
    static Map<Integer, Integer> countIds(ArrayList<String> data) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (String line : data) {
            if (line.isBlank()) continue;
            counts.merge(Integer.parseInt(line.trim()), 1, Integer::sum);
        }
        return counts;
    }

    // Sanalgan ID larni comparator bo'yicha saralab, birinchi 3 tasini ko'paytiradi
    static long productOfFirst3(Map<Integer, Integer> counts, Comparator<Map.Entry<Integer, Integer>> order) {
        return counts.entrySet().stream()
                .sorted(order)
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce(1, (x, y) -> x * y);
    }

    static void solution1(ArrayList<String> data) {
        // Eng ko'p uchraydigan 3 ta ID
        long result = productOfFirst3(countIds(data), Map.Entry.<Integer, Integer>comparingByValue().reversed());
        System.out.println("PART-1:" + result);
    }

    static void solution2(ArrayList<String> data) {
        // Eng kam uchraydigan 3 ta ID
        long result = productOfFirst3(countIds(data), Map.Entry.comparingByValue());
        System.out.println("PART-2:" + result);
    }
}
