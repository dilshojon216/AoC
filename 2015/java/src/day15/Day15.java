package day15;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day15 {
    private static final Pattern NUMBER = Pattern.compile("-?\\d+");
    private static final int TEASPOONS = 100;
    private static final int TARGET_CALORIES = 500;
    private static final int ANY = -1; // kaloriya cheklovi yo'q

    private final String taskInput;

    public Day15(String input) {
        this.taskInput = input;
    }

    public void solution() {
        try {
            String data = new String(Files.readAllBytes(new File(taskInput).toPath())).trim();
            int[][] ingredients = parse(data);
            System.out.println("Part 1: " + part1(ingredients));
            System.out.println("Part 2: " + part2(ingredients));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // Har bir qator: [capacity, durability, flavor, texture, calories]
    static int[][] parse(String data) {
        List<int[]> rows = new ArrayList<>();
        for (String line : data.split("\n")) {
            Matcher m = NUMBER.matcher(line);
            int[] props = new int[5];
            int k = 0;
            while (m.find() && k < 5) props[k++] = Integer.parseInt(m.group());
            if (k == 5) rows.add(props);
        }
        return rows.toArray(new int[0][]);
    }

    // Kaloriyadan boshqa 4 xususiyat yig'indisi (manfiy -> 0) ko'paytmasi
    static long score(int[][] ing, int[] amounts) {
        long result = 1;
        for (int p = 0; p < 4; p++) {
            long total = 0;
            for (int i = 0; i < ing.length; i++) total += (long) amounts[i] * ing[i][p];
            result *= Math.max(0, total);
        }
        return result;
    }

    // i-ingredientdan boshlab qolgan qoshiqlarni barcha usullarda taqsimlash
    static long best(int[][] ing, int[] amounts, int i, int left, int calories) {
        if (i == ing.length - 1) {
            amounts[i] = left; // oxirgisi qolganini oladi: yig'indi doim 100
            if (calories != ANY && calories(ing, amounts) != calories) return 0;
            return score(ing, amounts);
        }
        long top = 0;
        for (int a = 0; a <= left; a++) {
            amounts[i] = a;
            top = Math.max(top, best(ing, amounts, i + 1, left - a, calories));
        }
        return top;
    }

    static long part1(int[][] ing) {
        return best(ing, new int[ing.length], 0, TEASPOONS, ANY);
    }

    static int calories(int[][] ing, int[] amounts) {
        int total = 0;
        for (int i = 0; i < ing.length; i++) total += amounts[i] * ing[i][4];
        return total;
    }

    // Faqat kaloriyasi aynan 500 bo'lgan retseptlar hisobga olinadi
    static long part2(int[][] ing) {
        return best(ing, new int[ing.length], 0, TEASPOONS, TARGET_CALORIES);
    }
}
