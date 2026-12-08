package day8;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class Day8 {
    private final String taskInput;

    public Day8(String input) {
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

    static String value(ArrayList<String> data, int row) {
        return data.get(row).split(":")[1].trim();
    }

    // N-qadamda N-harfdan boshlab N ta harf teskari tartibda oxiriga qo'shiladi
    static String extend(String seed, int size) {
        StringBuilder text = new StringBuilder(seed);
        for (int n = 1; text.length() < size; n++) {
            text.append(new StringBuilder(text.substring(n - 1, 2 * n - 1)).reverse());
        }
        return text.toString();
    }

    static String password(ArrayList<String> data) {
        int start = Integer.parseInt(value(data, 1)) - 1; // shartda sanoq 1 dan
        int end = start + Integer.parseInt(value(data, 2));
        return extend(value(data, 0), end).substring(start, end);
    }

    static void solution1(ArrayList<String> data) {
        System.out.println("PART-1:" + password(data));
    }

    static final long SHIFT = 100_000_000_000_000L;

    // Cheksiz satrning p-harfi (sanoq 1 dan): qayerdan ko'chirilganini orqaga kuzatamiz
    static char letter(String seed, long p) {
        while (p > seed.length()) {
            long m = p - seed.length();
            long n = (long) ((Math.sqrt(8.0 * m + 1) - 1) / 2);
            while (n * (n + 1) / 2 < m) n++;
            while (n * (n - 1) / 2 >= m) n--;
            p = 2 * n - (m - n * (n - 1) / 2);
        }
        return seed.charAt((int) p - 1);
    }

    static void solution2(ArrayList<String> data) {
        long start = Long.parseLong(value(data, 1)) + SHIFT;
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < Integer.parseInt(value(data, 2)); i++) {
            result.append(letter(value(data, 0), start + i));
        }
        System.out.println("PART-2:" + result);
    }
}
