package day21;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.regex.Pattern;

public class Day21 {
    private final String taskInput;

    public Day21(String input) {
        this.taskInput = input;
    }

    public void solution() {
        try {
            String data = new String(Files.readAllBytes(new File(taskInput).toPath())).trim();
            System.out.println("Part 1: " + part1(data));
            System.out.println("Part 2: " + part2(data));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static int[] numbers(String data) {
        return Pattern.compile("\\d+").matcher(data).results()
                .mapToInt(m -> Integer.parseInt(m.group())).toArray();
    }

    static boolean wins(int hp, int damage, int armor, int bossHp, int bossDamage, int bossArmor) {
        int mine = Math.max(1, damage - bossArmor);
        int his = Math.max(1, bossDamage - armor);
        // nechta zarbada o'ldirishini solishtiramiz (o'yinchi birinchi uradi)
        return (bossHp + mine - 1) / mine <= (hp + his - 1) / his;
    }

    static int part1(String data) {
        return costs(data)[0];
    }

    // eng qimmat, lekin baribir yutqazadigan to'plam
    static int part2(String data) {
        return costs(data)[1];
    }

    // {eng arzon g'alaba, eng qimmat mag'lubiyat}
    static int[] costs(String data) {
        int[] boss = numbers(data);
        // {narx, zarar, zirh}
        int[][] weapons = {{8, 4, 0}, {10, 5, 0}, {25, 6, 0}, {40, 7, 0}, {74, 8, 0}};
        int[][] armors = {{0, 0, 0}, {13, 0, 1}, {31, 0, 2}, {53, 0, 3}, {75, 0, 4}, {102, 0, 5}};
        // 0-indeks "uzuk yo'q"
        int[][] rings = {{0, 0, 0}, {25, 1, 0}, {50, 2, 0}, {100, 3, 0}, {20, 0, 1}, {40, 0, 2}, {80, 0, 3}};
        int best = Integer.MAX_VALUE;
        int worst = 0;
        for (int[] w : weapons) {
            for (int[] a : armors) {
                for (int i = 0; i < rings.length; i++) {
                    for (int j = 0; j < rings.length; j++) {
                        // bir xil uzukni ikki marta olib bo'lmaydi
                        if (i == j && i != 0) continue;
                        int cost = w[0] + a[0] + rings[i][0] + rings[j][0];
                        int damage = w[1] + a[1] + rings[i][1] + rings[j][1];
                        int armor = w[2] + a[2] + rings[i][2] + rings[j][2];
                        if (wins(100, damage, armor, boss[0], boss[1], boss[2])) {
                            best = Math.min(best, cost);
                        } else {
                            worst = Math.max(worst, cost);
                        }
                    }
                }
            }
        }
        return new int[]{best, worst};
    }
}
