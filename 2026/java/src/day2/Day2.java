package day2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class Day2 {
    private final String taskInput;

    public Day2(String input) {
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

    // Nuqtalar shu tartibda takrorlanadi; robot qizildan (r) boshlaydi
    static final String WAYPOINTS = "roygbv";

    // cur dan keyingi `color` nuqtasigacha masofa: 1..6 (xuddi shu rangga to'liq sikl = 6)
    static int distance(int cur, char color) {
        int next = WAYPOINTS.indexOf(color);
        int d = Math.floorMod(next - cur, WAYPOINTS.length());
        return d == 0 ? WAYPOINTS.length() : d;
    }

    static long totalDistance(String program) {
        long total = 0;
        int cur = 0;
        for (char c : program.toCharArray()) {
            if (WAYPOINTS.indexOf(c) < 0) continue; // bo'shliq va qator oxirlari
            total += distance(cur, c);
            cur = WAYPOINTS.indexOf(c);
        }
        return total;
    }

    static void solution1(ArrayList<String> data) {
        long result = totalDistance(String.join("", data));
        System.out.println("PART-1:" + result);
    }

    // Har qadamda qolgan ranglar ichidan eng uzoq masofa beradiganini tanlaymiz (greedy).
    // Masofalar har xil (1..6), shuning uchun tanlov doim yagona.
    static long maxDistance(String program) {
        int[] left = new int[WAYPOINTS.length()];
        int remaining = 0;
        for (char c : program.toCharArray()) {
            int i = WAYPOINTS.indexOf(c);
            if (i >= 0) { left[i]++; remaining++; }
        }
        long total = 0;
        int cur = 0;
        for (; remaining > 0; remaining--) {
            int best = -1, bestDist = 0;
            for (int i = 0; i < left.length; i++) {
                if (left[i] == 0) continue;
                int d = distance(cur, WAYPOINTS.charAt(i));
                if (d > bestDist) { bestDist = d; best = i; }
            }
            left[best]--;
            total += bestDist;
            cur = best;
        }
        return total;
    }

    static void solution2(ArrayList<String> data) {
        long result = maxDistance(String.join("", data));
        System.out.println("PART-2:" + result);
    }
}
