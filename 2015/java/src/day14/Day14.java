package day14;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day14 {
    private static final Pattern REINDEER_REGEX =
            Pattern.compile("(\\w+) can fly (\\d+) km/s for (\\d+) seconds, but then must rest for (\\d+) seconds\\.");
    private static final int RACE_SECONDS = 2503;

    record Reindeer(String name, int speed, int fly, int rest) {}

    private final String taskInput;

    public Day14(String input) {
        this.taskInput = input;
    }

    public void solution() {
        try {
            String data = new String(Files.readAllBytes(new File(taskInput).toPath())).trim();
            List<Reindeer> herd = parse(data);
            System.out.println("Part 1: " + part1(herd, RACE_SECONDS));
            System.out.println("Part 2: " + part2(herd, RACE_SECONDS));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static List<Reindeer> parse(String data) {
        List<Reindeer> herd = new ArrayList<>();
        for (String line : data.split("\n")) {
            Matcher m = REINDEER_REGEX.matcher(line);
            if (m.find()) {
                herd.add(new Reindeer(m.group(1), Integer.parseInt(m.group(2)),
                        Integer.parseInt(m.group(3)), Integer.parseInt(m.group(4))));
            }
        }
        return herd;
    }

    // t soniyada bosib o'tilgan masofa: to'liq sikllar + oxirgi chala sikldagi uchish
    static int distance(Reindeer r, int t) {
        int cycle = r.fly() + r.rest();
        int fullCycles = t / cycle;
        int flyingInLast = Math.min(t % cycle, r.fly());
        return (fullCycles * r.fly() + flyingInLast) * r.speed();
    }

    static int part1(List<Reindeer> herd, int t) {
        int best = 0;
        for (Reindeer r : herd) best = Math.max(best, distance(r, t));
        return best;
    }

    // Har soniya oxirida peshqadam(lar)ga 1 ochko; eng ko'p ochko javob
    static int part2(List<Reindeer> herd, int t) {
        int[] points = new int[herd.size()];
        int[] dist = new int[herd.size()];
        for (int s = 1; s <= t; s++) {
            int lead = 0;
            for (int i = 0; i < herd.size(); i++) {
                dist[i] = distance(herd.get(i), s);
                lead = Math.max(lead, dist[i]);
            }
            for (int i = 0; i < herd.size(); i++) if (dist[i] == lead) points[i]++;
        }
        int best = 0;
        for (int p : points) best = Math.max(best, p);
        return best;
    }
}
