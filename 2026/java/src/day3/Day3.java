package day3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class Day3 {
    private final String taskInput;

    public Day3(String input) {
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

    static boolean tree(ArrayList<String> map, int r, int c) {
        return map.get(r).charAt(c) == '#';
    }

    // Yuqori tomonni tanlaymiz (bir qatordagi ikki daraxt, oralig'i d),
    // keyin d qator pastda o'sha ikki ustunda ham daraxt borligini tekshiramiz.
    static long countSquares(ArrayList<String> map) {
        long count = 0;
        for (int r = 0; r < map.size(); r++) {
            int width = map.get(r).length();
            for (int a = 0; a < width; a++) {
                if (!tree(map, r, a)) continue;
                for (int b = a + 1; b < width; b++) {
                    int below = r + (b - a);
                    if (below >= map.size()) break; // b kattalashsa, yanada pastga chiqib ketadi
                    if (tree(map, r, b) && tree(map, below, a) && tree(map, below, b)) count++;
                }
            }
        }
        return count;
    }

    static void solution1(ArrayList<String> data) {
        long result = countSquares(data);
        System.out.println("PART-1:" + result);
    }

    static boolean hasTree(ArrayList<String> map, int r, int c) {
        return r >= 0 && r < map.size() && c >= 0 && c < map.get(r).length() && tree(map, r, c);
    }

    // Har qanday burilishdagi kvadratlar: p -> q ni tomon deb olamiz,
    // qolgan ikki burchak shu vektorni 90 gradusga burish bilan topiladi.
    // Har bir kvadrat 4 ta tomoni orqali 4 marta sanaladi.
    static long countRotatedSquares(ArrayList<String> map) {
        ArrayList<int[]> trees = new ArrayList<>();
        for (int r = 0; r < map.size(); r++)
            for (int c = 0; c < map.get(r).length(); c++)
                if (tree(map, r, c)) trees.add(new int[]{r, c});
        long found = 0;
        for (int[] p : trees) {
            for (int[] q : trees) {
                if (p == q) continue;
                int dr = q[0] - p[0], dc = q[1] - p[1];
                // (dr, dc) ni 90 gradus burish -> (dc, -dr)
                if (hasTree(map, q[0] + dc, q[1] - dr) && hasTree(map, p[0] + dc, p[1] - dr)) found++;
            }
        }
        return found / 4;
    }

    static void solution2(ArrayList<String> data) {
        long result = countRotatedSquares(data);
        System.out.println("PART-2:" + result);
    }
}
