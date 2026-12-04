package day4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class Day4 {
    private final String taskInput;

    public Day4(String input) {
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

    // p mos keladi, agar i % p bir xil bo'lgan o'rinlarda
    // ko'pi bilan bitta xil ma'lum rang uchrasa ('?' istalgan rang).
    static boolean fits(String code, int p) {
        for (int start = 0; start < p; start++) {
            char seen = '?';
            for (int i = start; i < code.length(); i += p) {
                char c = code.charAt(i);
                if (c == '?') continue;
                if (seen != '?' && seen != c) return false;
                seen = c;
            }
        }
        return true;
    }

    static int shortestPeriod(String code) {
        for (int p = 1; p < code.length(); p++)
            if (fits(code, p)) return p;
        return code.length();
    }

    static void solution1(ArrayList<String> data) {
        long result = 0;
        for (String line : data) result += shortestPeriod(line.trim());
        System.out.println("PART-1:" + result);
    }

    static void solution2(ArrayList<String> data) {
        // Hamma qatorlar aslida bitta uzun barkod
        StringBuilder code = new StringBuilder();
        for (String line : data) code.append(line.trim());
        long result = shortestPeriod(code.toString());
        System.out.println("PART-2:" + result);
    }
}
