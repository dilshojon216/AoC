package day11;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Day11 {
    private static final long START = 2026;
    private final String taskInput;

    /** add bo'lsa acc = acc + x, aks holda acc = x - acc; sign: ' ', '<' yoki '>'. */
    record Instr(boolean add, long x, char sign, long y) {}

    public Day11(String input) {
        taskInput = input;
    }

    public void solution() {
        try (BufferedReader br = new BufferedReader(new FileReader(taskInput))) {
            ArrayList<String> data = new ArrayList<>();
            String line;
            while ((line = br.readLine()) != null) {
                data.add(line);
            }
            System.out.println("PART-1:" + solution1(data));
            System.out.println("PART-2:" + solution2(data));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    static List<Instr> parse(List<String> data) {
        List<Instr> program = new ArrayList<>();
        for (String line : data) {
            if (line.isBlank()) continue;
            List<String> w = Arrays.asList(line.trim().split("\\s+"));
            boolean add = w.get(2).equals("acc");
            long x = Long.parseLong(add ? w.get(4) : w.get(2));
            int at = w.indexOf("if");
            char sign = at < 0 ? ' ' : w.get(at + 2).charAt(0);
            long y = at < 0 ? 0 : Long.parseLong(w.get(at + 3));
            program.add(new Instr(add, x, sign, y));
        }
        return program;
    }

    static long run(List<Instr> program, long acc) {
        for (Instr in : program) {
            if (in.sign() == '<' && !(acc < in.y()) || in.sign() == '>' && !(acc > in.y())) continue;
            acc = in.add() ? acc + in.x() : in.x() - acc;
        }
        return acc;
    }

    static long solution1(List<String> data) {
        return run(parse(data), START);
    }

    private static final long INF = 1_000_000_000_000_000_000L;

    /** Kesishgan yoki yonma-yon oraliqlarni birlashtiradi. */
    static List<long[]> merge(List<long[]> spans) {
        spans.sort((p, q) -> Long.compare(p[0], q[0]));
        List<long[]> out = new ArrayList<>();
        for (long[] s : spans) {
            long[] last = out.isEmpty() ? null : out.get(out.size() - 1);
            if (last != null && s[0] <= last[1] + 1) last[1] = Math.max(last[1], s[1]);
            else out.add(new long[] {s[0], s[1]});
        }
        return out;
    }

    static void clip(List<long[]> spans, long lo, long hi, List<long[]> out) {
        for (long[] s : spans) {
            long a = Math.max(s[0], lo), b = Math.min(s[1], hi);
            if (a <= b) out.add(new long[] {a, b});
        }
    }

    /** Oxiridan boshiga: qaysi boshlang'ich qiymatlar target'ga olib keladi. */
    static List<long[]> preimage(List<Instr> program, long target) {
        List<long[]> spans = new ArrayList<>();
        spans.add(new long[] {target, target});
        for (int i = program.size() - 1; i >= 0; i--) {
            Instr in = program.get(i);
            List<long[]> moved = new ArrayList<>(spans.size());
            for (long[] s : spans) {
                moved.add(in.add() ? new long[] {s[0] - in.x(), s[1] - in.x()} : new long[] {in.x() - s[1], in.x() - s[0]});
            }
            if (in.sign() == ' ') {
                spans = merge(moved);
                continue;
            }
            List<long[]> next = new ArrayList<>();
            if (in.sign() == '<') {
                clip(spans, in.y(), INF, next);
                clip(moved, -INF, in.y() - 1, next);
            } else {
                clip(spans, -INF, in.y(), next);
                clip(moved, in.y() + 1, INF, next);
            }
            spans = merge(next);
        }
        return spans;
    }

    static long solution2(List<String> data) {
        long total = 0;
        for (long[] s : preimage(parse(data), START)) total += s[1] - s[0] + 1;
        return total;
    }
}
