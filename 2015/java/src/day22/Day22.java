package day22;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.regex.Pattern;

public class Day22 {
    private final String taskInput;

    public Day22(String input) {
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

    record State(int spent, int hp, int mana, int boss, int shield, int poison, int recharge) {
        // har navbat boshida ta'sirlar ishlaydi
        State tick() {
            return new State(spent, hp,
                    mana + (recharge > 0 ? 101 : 0),
                    boss - (poison > 0 ? 3 : 0),
                    Math.max(0, shield - 1), Math.max(0, poison - 1), Math.max(0, recharge - 1));
        }
    }

    // Dijkstra: sarflangan mana bo'yicha eng arzon holat birinchi chiqadi
    static int cheapest(int hp, int mana, int bossHp, int bossDamage, boolean hard) {
        // {narx, zarar, davolash, shield, poison, recharge}
        int[][] spells = {{53, 4, 0, 0, 0, 0}, {73, 2, 2, 0, 0, 0}, {113, 0, 0, 6, 0, 0},
                {173, 0, 0, 0, 6, 0}, {229, 0, 0, 0, 0, 5}};
        PriorityQueue<State> queue = new PriorityQueue<>((x, y) -> Integer.compare(x.spent(), y.spent()));
        Set<State> seen = new HashSet<>();
        queue.add(new State(0, hp, mana, bossHp, 0, 0, 0));
        while (!queue.isEmpty()) {
            State s = queue.poll();
            if (s.boss() <= 0) return s.spent();
            if (!seen.add(new State(0, s.hp(), s.mana(), s.boss(), s.shield(), s.poison(), s.recharge()))) continue;
            if (hard) { // qiyin rejim: o'yinchi navbati boshida 1 HP ketadi
                if (s.hp() <= 1) continue;
                s = new State(s.spent(), s.hp() - 1, s.mana(), s.boss(), s.shield(), s.poison(), s.recharge());
            }
            State now = s.tick(); // o'yinchi navbati
            if (now.boss() <= 0) return now.spent();
            for (int[] c : spells) {
                if (c[0] > now.mana() || (c[3] > 0 && now.shield() > 0)
                        || (c[4] > 0 && now.poison() > 0) || (c[5] > 0 && now.recharge() > 0)) {
                    continue;
                }
                State cast = new State(now.spent() + c[0], now.hp() + c[2], now.mana() - c[0], now.boss() - c[1],
                        now.shield() + c[3], now.poison() + c[4], now.recharge() + c[5]);
                int armor = cast.shield() > 0 ? 7 : 0;
                State next = cast.tick(); // boss navbati
                if (next.boss() > 0) {
                    int left = next.hp() - Math.max(1, bossDamage - armor);
                    if (left <= 0) continue;
                    next = new State(next.spent(), left, next.mana(), next.boss(),
                            next.shield(), next.poison(), next.recharge());
                }
                queue.add(next);
            }
        }
        return -1;
    }

    static int part1(String data) {
        int[] boss = numbers(data);
        return cheapest(50, 500, boss[0], boss[1], false);
    }

    static int part2(String data) {
        int[] boss = numbers(data);
        return cheapest(50, 500, boss[0], boss[1], true);
    }
}
