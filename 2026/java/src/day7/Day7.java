package day7;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day7 {
    private final String taskInput;

    public Day7(String input) {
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

    static final Pattern AT = Pattern.compile("(\\w+) is at (-?\\d+),(-?\\d+)");
    static final Pattern OFFSET = Pattern.compile("(\\w+) is ([+-]\\d+),([+-]\\d+) from (\\w+)");
    static final Pattern BETWEEN = Pattern.compile("(\\w+) is between (\\w+) and (\\w+)");

    /** second == null bo'lsa siljish (dx, dy), aks holda ikki nuqta o'rtasi. */
    record Rule(String name, String first, String second, long dx, long dy) {
    }

    /** Yangi nuqta chiqmay qolguncha ko'rsatmalarni takror-takror qo'llaydi. */
    static Map<String, long[]> resolve(List<String> data) {
        Map<String, long[]> known = new HashMap<>();
        List<Rule> pending = new ArrayList<>();
        for (String line : data) {
            Matcher m;
            if ((m = AT.matcher(line.trim())).matches()) {
                known.put(m.group(1), new long[]{Long.parseLong(m.group(2)), Long.parseLong(m.group(3))});
            } else if ((m = OFFSET.matcher(line.trim())).matches()) {
                pending.add(new Rule(m.group(1), m.group(4), null,
                        Long.parseLong(m.group(2)), Long.parseLong(m.group(3))));
            } else if ((m = BETWEEN.matcher(line.trim())).matches()) {
                pending.add(new Rule(m.group(1), m.group(2), m.group(3), 0, 0));
            }
        }
        boolean changed = true;
        while (changed) {
            changed = false;
            for (Rule rule : pending) {
                long[] a = known.get(rule.first());
                if (known.containsKey(rule.name()) || a == null) continue;
                if (rule.second() == null) {
                    known.put(rule.name(), new long[]{a[0] + rule.dx(), a[1] + rule.dy()});
                } else {
                    long[] b = known.get(rule.second());
                    if (b == null) continue;
                    known.put(rule.name(), new long[]{(a[0] + b[0]) / 2, (a[1] + b[1]) / 2});
                }
                changed = true;
            }
        }
        return known;
    }

    static void solution1(ArrayList<String> data) {
        long[] shovel = resolve(data).get("SHOVEL");
        System.out.println("PART-1:" + shovel[0] + "," + shovel[1]);
    }

    /** Hisob tub modul bo'yicha: 1/2 ham aniq, yaxlitlash xatosi yo'q. */
    static final long MOD = 1_000_000_007L;

    /** sum(coef * nuqta) = (value[0], value[1]) */
    record Equation(Map<String, Long> row, long[] value) {
    }

    static Equation equation(String line) {
        Map<String, Long> row = new HashMap<>();
        long[] value = {0, 0};
        Matcher m;
        if ((m = AT.matcher(line)).matches()) {
            add(row, m.group(1), 1);
            value = new long[]{Long.parseLong(m.group(2)), Long.parseLong(m.group(3))};
        } else if ((m = OFFSET.matcher(line)).matches()) {
            add(row, m.group(1), 1);
            add(row, m.group(4), -1);
            value = new long[]{Long.parseLong(m.group(2)), Long.parseLong(m.group(3))};
        } else if ((m = BETWEEN.matcher(line)).matches()) {
            add(row, m.group(1), 2);
            add(row, m.group(2), -1);
            add(row, m.group(3), -1);
        } else {
            return null;
        }
        value[0] = Math.floorMod(value[0], MOD);
        value[1] = Math.floorMod(value[1], MOD);
        return new Equation(row, value);
    }

    static void add(Map<String, Long> row, String name, long coef) {
        long sum = Math.floorMod(row.getOrDefault(name, 0L) + coef, MOD);
        if (sum == 0) row.remove(name);
        else row.put(name, sum);
    }

    /** target -= factor * other */
    static void subtract(Equation target, Equation other, long factor) {
        other.row().forEach((name, coef) -> add(target.row(), name, -(factor * coef % MOD)));
        for (int i = 0; i < 2; i++) {
            target.value()[i] = Math.floorMod(target.value()[i] - factor * other.value()[i] % MOD, MOD);
        }
    }

    static long power(long base, long exponent) {
        long result = 1;
        for (; exponent > 0; exponent >>= 1) {
            if ((exponent & 1) == 1) result = result * base % MOD;
            base = base * base % MOD;
        }
        return result;
    }

    /** Gauss-Jordan: bir-biriga bog'liq ko'rsatmalarni ham yechadi. */
    static Map<String, long[]> eliminate(List<String> data) {
        Map<String, Equation> pivots = new HashMap<>();
        for (String line : data) {
            Equation eq = equation(line.trim());
            if (eq == null) continue;
            for (String name : new ArrayList<>(eq.row().keySet())) {
                if (pivots.containsKey(name) && eq.row().containsKey(name)) {
                    subtract(eq, pivots.get(name), eq.row().get(name));
                }
            }
            if (eq.row().isEmpty()) {
                if (eq.value()[0] != 0 || eq.value()[1] != 0) throw new IllegalStateException("ziddiyat");
                continue;
            }
            String pivot = eq.row().keySet().iterator().next();
            long inverse = power(eq.row().get(pivot), MOD - 2);
            eq.row().replaceAll((name, coef) -> coef * inverse % MOD);
            eq.value()[0] = eq.value()[0] * inverse % MOD;
            eq.value()[1] = eq.value()[1] * inverse % MOD;
            for (Equation other : pivots.values()) {
                Long coef = other.row().get(pivot);
                if (coef != null) subtract(other, eq, coef);
            }
            pivots.put(pivot, eq);
        }
        Map<String, long[]> solved = new HashMap<>();
        pivots.forEach((name, eq) -> {
            if (eq.row().size() == 1) solved.put(name, new long[]{signed(eq.value()[0]), signed(eq.value()[1])});
        });
        return solved;
    }

    static long signed(long v) {
        return v > MOD / 2 ? v - MOD : v;
    }

    static void solution2(ArrayList<String> data) {
        long[] x = eliminate(data).get("X");
        System.out.println("PART-2:" + x[0] + "," + x[1]);
    }
}
