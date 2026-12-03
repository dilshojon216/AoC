package day16;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day16 {
    // MFCSAM ko'rsatgan natija
    static final Map<String, Integer> TAPE = Map.of(
            "children", 3, "cats", 7, "samoyeds", 2, "pomeranians", 3, "akitas", 0,
            "vizslas", 0, "goldfish", 5, "trees", 3, "cars", 2, "perfumes", 1);
    private static final Pattern SUE = Pattern.compile("Sue (\\d+): (.*)");
    private static final Pattern PROP = Pattern.compile("(\\w+): (\\d+)");

    private final String taskInput;

    public Day16(String input) {
        this.taskInput = input;
    }

    public void solution() {
        try {
            String data = new String(Files.readAllBytes(new File(taskInput).toPath())).trim();
            System.out.println("Part 1: " + part1(data));
            System.out.println("Part 2: " + find(data, Day16::ranged));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // 1-qism: ma'lum bo'lgan har bir qiymat aynan teng bo'lishi kerak
    static boolean exact(String key, int have) {
        return TAPE.get(key) == have;
    }

    // 2-qism: cats/trees -> ko'proq, pomeranians/goldfish -> kamroq, qolganlari aynan teng
    static boolean ranged(String key, int have) {
        return switch (key) {
            case "cats", "trees" -> have > TAPE.get(key);
            case "pomeranians", "goldfish" -> have < TAPE.get(key);
            default -> exact(key, have);
        };
    }

    static int part1(String data) {
        return find(data, Day16::exact);
    }

    // Xotirada yo'q narsalar tekshirilmaydi: faqat ma'lum 3 tasi mos kelsa yetarli
    static int find(String data, java.util.function.BiPredicate<String, Integer> rule) {
        for (String line : data.split("\n")) {
            Matcher sue = SUE.matcher(line);
            if (!sue.find()) continue;
            boolean ok = true;
            Matcher p = PROP.matcher(sue.group(2));
            while (ok && p.find()) ok = rule.test(p.group(1), Integer.parseInt(p.group(2)));
            if (ok) return Integer.parseInt(sue.group(1));
        }
        return -1;
    }
}
