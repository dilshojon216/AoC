package day2;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Day2 {
    // panellar rasm ko'rinishida: bo'sh joy (' ') — tugma yo'q
    private static final String[] SQUARE = {"123", "456", "789"};
    private static final String[] DIAMOND = {"  1  ", " 234 ", "56789", " ABC ", "  D  "};

    private final String inputPath;

    public Day2(String inputPath) {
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

    static String press(String input, String[] pad) {
        // 5 tugmasidan boshlaymiz
        int row = 0;
        while (pad[row].indexOf('5') < 0) row++;
        int col = pad[row].indexOf('5');
        StringBuilder code = new StringBuilder();
        for (String line : input.split("\\s+")) {
            for (char letter : line.toCharArray()) {
                int r = row, c = col;
                switch (letter) {
                    case 'U' -> r--;
                    case 'D' -> r++;
                    case 'L' -> c--;
                    case 'R' -> c++;
                    default -> throw new IllegalArgumentException("noma'lum harf: " + letter);
                }
                // panel ichida va u yerda tugma bo'lsagina yuramiz, aks holda joyida qolamiz
                if (r >= 0 && r < pad.length && c >= 0 && c < pad[r].length() && pad[r].charAt(c) != ' ') {
                    row = r;
                    col = c;
                }
            }
            // qator tugadi: shu tugmani yozamiz
            code.append(pad[row].charAt(col));
        }
        return code.toString();
    }

    public static String part1(String input) {
        return press(input, SQUARE);
    }

    public static String part2(String input) {
        return press(input, DIAMOND);
    }
}
