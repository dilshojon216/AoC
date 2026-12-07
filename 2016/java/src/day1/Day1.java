package day1;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

public class Day1 {
    // 0=Shimol 1=Sharq 2=Janub 3=G'arb
    private static final int[][] MOVES = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

    private record Point(int x, int y) {
        int distance() {
            return Math.abs(x) + Math.abs(y);
        }
    }

    private final String inputPath;

    public Day1(String inputPath) {
        this.inputPath = inputPath;
    }

    public void solution() {
        try {
            String input = Files.readString(Path.of(inputPath)).trim();
            System.out.println("Part 1: " + part1(input));
            System.out.println("Part 2: " + part2(input));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    // Java'da -1 % 4 = -1, shuning uchun chapga burilish +3
    private static int turn(int direction, String step) {
        return (direction + (step.charAt(0) == 'R' ? 1 : 3)) % 4;
    }

    public static int part1(String input) {
        int x = 0, y = 0, direction = 0;
        for (String step : input.split(", ")) {
            direction = turn(direction, step);
            int length = Integer.parseInt(step.substring(1));
            x += MOVES[direction][0] * length;
            y += MOVES[direction][1] * length;
        }
        return new Point(x, y).distance();
    }

    public static int part2(String input) {
        int x = 0, y = 0, direction = 0;
        Set<Point> visited = new HashSet<>();
        visited.add(new Point(0, 0));
        for (String step : input.split(", ")) {
            direction = turn(direction, step);
            int length = Integer.parseInt(step.substring(1));
            for (int i = 0; i < length; i++) {
                x += MOVES[direction][0];
                y += MOVES[direction][1];
                Point point = new Point(x, y);
                // add false qaytarsa, nuqta avval bosilgan
                if (!visited.add(point)) {
                    return point.distance();
                }
            }
        }
        return -1;
    }
}
