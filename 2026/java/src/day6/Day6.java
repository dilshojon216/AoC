package day6;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Day6 {
    private final String taskInput;

    public Day6(String input) {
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
            solution2(data, taskInput.replace(".txt", "_anchors.txt"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    static Map<Integer, Set<Integer>> parse(ArrayList<String> data) {
        Map<Integer, Set<Integer>> graph = new HashMap<>();
        for (String line : data) {
            if (line.isBlank()) continue;
            String[] parts = line.trim().split("-");
            int light = Integer.parseInt(parts[0]);
            for (String other : parts[1].split(",")) {
                int o = Integer.parseInt(other);
                graph.computeIfAbsent(light, k -> new HashSet<>()).add(o);
                graph.computeIfAbsent(o, k -> new HashSet<>()).add(light);
            }
        }
        return graph;
    }

    static Map<Integer, Integer> distances(Map<Integer, Set<Integer>> graph, int start) {
        Map<Integer, Integer> dist = new HashMap<>();
        dist.put(start, 0);
        ArrayDeque<Integer> queue = new ArrayDeque<>(List.of(start));
        while (!queue.isEmpty()) {
            int light = queue.poll();
            for (int neighbour : graph.get(light)) {
                if (!dist.containsKey(neighbour)) {
                    dist.put(neighbour, dist.get(light) + 1);
                    queue.add(neighbour);
                }
            }
        }
        return dist;
    }

    static void solution1(ArrayList<String> data) {
        Map<Integer, Set<Integer>> graph = parse(data);
        int side = (int) Math.round(Math.sqrt(graph.size()));
        List<Map<Integer, Integer>> fromCorner = new ArrayList<>();
        for (var entry : graph.entrySet()) {
            if (entry.getValue().size() == 2) fromCorner.add(distances(graph, entry.getKey()));
        }
        long result = -1;
        for (int light : graph.keySet()) {
            boolean middle = true;
            for (var dist : fromCorner) {
                if (dist.get(light) != side - 1) middle = false;
            }
            if (middle) result = light;
        }
        System.out.println("PART-1:" + result);
    }

    /** Setkani ixtiyoriy yo'nalishda koordinatalarga joylaydi: dA = x + y, dB = (side-1-x) + y. */
    static Map<Integer, long[]> embed(Map<Integer, Set<Integer>> graph) {
        int side = (int) Math.round(Math.sqrt(graph.size()));
        List<Integer> corners = new ArrayList<>();
        for (var entry : graph.entrySet()) {
            if (entry.getValue().size() == 2) corners.add(entry.getKey());
        }
        Map<Integer, Integer> distA = distances(graph, corners.get(0));
        int cornerB = corners.stream().filter(c -> distA.get(c) == side - 1).findFirst().orElseThrow();
        Map<Integer, Integer> distB = distances(graph, cornerB);
        Map<Integer, long[]> pos = new HashMap<>();
        for (int light : graph.keySet()) {
            int a = distA.get(light), b = distB.get(light);
            pos.put(light, new long[]{(a - b + side - 1) / 2, (a + b - (side - 1)) / 2});
        }
        return pos;
    }

    /** Uchta chiroq berilgan joyga tushadigan qilib setkani burib/aylantiradi. */
    static long[] orient(ArrayList<String> data, long[][] anchors, int light) {
        Map<Integer, long[]> pos = embed(parse(data));
        long[] t0 = {anchors[0][1], anchors[0][2]};
        long[] p0 = pos.get((int) anchors[0][0]);
        long[] p1 = pos.get((int) anchors[1][0]);
        long[] p2 = pos.get((int) anchors[2][0]);
        long[] d1 = {p1[0] - p0[0], p1[1] - p0[1]};
        long[] d2 = {p2[0] - p0[0], p2[1] - p0[1]};
        long[][] e = {
                {anchors[1][1] - t0[0], anchors[2][1] - t0[0]},
                {anchors[1][2] - t0[1], anchors[2][2] - t0[1]}};
        long det = d1[0] * d2[1] - d1[1] * d2[0];
        long[][] adj = {{d2[1], -d2[0]}, {-d1[1], d1[0]}}; // det * (D teskarisi)
        long rx = pos.get(light)[0] - p0[0], ry = pos.get(light)[1] - p0[1];
        long[] out = new long[2];
        for (int i = 0; i < 2; i++) {
            long m0 = e[i][0] * adj[0][0] + e[i][1] * adj[1][0];
            long m1 = e[i][0] * adj[0][1] + e[i][1] * adj[1][1];
            long numerator = m0 * rx + m1 * ry;
            if (numerator % det != 0) throw new IllegalStateException("butun koordinata chiqmadi");
            out[i] = t0[i] + numerator / det;
        }
        return out;
    }

    /**
     * Anchor fayli git'ga kirmaydi (ma'lumot shart matnidan).
     * Format: uch qator "chiroq x y", oxirgi qator qidirilayotgan chiroq raqami.
     */
    static void solution2(ArrayList<String> data, String anchorsFile) throws IOException {
        List<String> rows = Files.readAllLines(Path.of(anchorsFile));
        long[][] anchors = new long[3][];
        for (int i = 0; i < 3; i++) {
            anchors[i] = Arrays.stream(rows.get(i).trim().split(" ")).mapToLong(Long::parseLong).toArray();
        }
        long[] xy = orient(data, anchors, Integer.parseInt(rows.get(3).trim()));
        System.out.println("PART-2:" + xy[0] + "," + xy[1]);
    }
}
