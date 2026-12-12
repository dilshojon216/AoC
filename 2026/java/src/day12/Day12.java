package day12;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Day12 {
    private static final char START = 'T';
    private static final int EXPANSIONS = 8;
    private static final long INF = Long.MAX_VALUE / 4;
    private static final int UP = 0, DOWN = 1, LEFT = 2, RIGHT = 3;
    // eshikdan qo'shni xonaga: {dr, dc, qarshi eshik}
    private static final int[][] STEP = {{-1, 0, DOWN}, {1, 0, UP}, {0, -1, RIGHT}, {0, 1, LEFT}};

    private final String taskInput;

    public Day12(String input) {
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

    /** Xona: nomlar jadvali va devor/bo'sh jadvali */
    record Room(String[] names, String[] plan) {}

    static Map<Character, Room> parse(ArrayList<String> data) {
        Map<Character, Room> rooms = new HashMap<>();
        int i = 0;
        while (i < data.size()) {
            String line = data.get(i).trim();
            if (!line.startsWith("Room")) {
                i++;
                continue;
            }
            char name = line.charAt(line.indexOf('"') + 1);
            i += 2;
            ArrayList<String> names = new ArrayList<>();
            while (i < data.size() && !data.get(i).isBlank()) names.add(data.get(i++).trim());
            i++;
            ArrayList<String> plan = new ArrayList<>();
            while (i < data.size() && !data.get(i).isBlank()) plan.add(data.get(i++).trim());
            rooms.put(name, new Room(names.toArray(new String[0]), plan.toArray(new String[0])));
        }
        return rooms;
    }

    /** Har bir devordagi yagona ochiq katak: yuqori, pastki, chap, o'ng */
    static int[][] doorCells(String[] plan) {
        int n = plan.length;
        int left = 0, right = 0;
        for (int r = 0; r < n; r++) {
            if (plan[r].charAt(0) == '.') left = r;
            if (plan[r].charAt(n - 1) == '.') right = r;
        }
        return new int[][]{{0, plan[0].indexOf('.')}, {n - 1, plan[n - 1].indexOf('.')}, {left, 0}, {right, n - 1}};
    }

    /** Oddiy xonada 4 ta eshik orasidagi eng qisqa yo'l (BFS) */
    static long[][] leafMatrix(String[] plan) {
        int n = plan.length;
        int[][] doors = doorCells(plan);
        long[][] matrix = new long[4][4];
        for (int a = 0; a < 4; a++) {
            int[] dist = new int[n * n];
            Arrays.fill(dist, -1);
            ArrayDeque<Integer> queue = new ArrayDeque<>();
            dist[doors[a][0] * n + doors[a][1]] = 0;
            queue.add(doors[a][0] * n + doors[a][1]);
            while (!queue.isEmpty()) {
                int cur = queue.poll();
                int r = cur / n, c = cur % n;
                for (int[] d : new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
                    int nr = r + d[0], nc = c + d[1];
                    if (nr >= 0 && nr < n && nc >= 0 && nc < n && plan[nr].charAt(nc) == '.' && dist[nr * n + nc] < 0) {
                        dist[nr * n + nc] = dist[cur] + 1;
                        queue.add(nr * n + nc);
                    }
                }
            }
            for (int b = 0; b < 4; b++) {
                int d = dist[doors[b][0] * n + doors[b][1]];
                matrix[a][b] = d < 0 ? INF : d;
            }
        }
        return matrix;
    }

    /**
     * Xona jadvalidagi har bir nom o'rniga uning matritsasi qo'yiladi: tugunlar (katak, eshik);
     * katak ichida matritsa, qo'shni kataklar orasida 1 qadam. Natija: yangi xonaning markaziy 4 eshigi orasidagi masofalar.
     */
    static long[][] compose(String[] names, Map<Character, long[][]> matrices) {
        int n = names.length, mid = n / 2;
        int[] ports = {mid, (n - 1) * n + mid, mid * n, mid * n + n - 1};
        int[] doors = {UP, DOWN, LEFT, RIGHT};
        long[][] result = new long[4][4];
        for (int s = 0; s < 4; s++) {
            long[] dist = new long[n * n * 4];
            Arrays.fill(dist, INF);
            int source = ports[s] * 4 + doors[s];
            dist[source] = 0;
            PriorityQueue<long[]> heap = new PriorityQueue<>((x, y) -> Long.compare(x[0], y[0]));
            heap.add(new long[]{0, source});
            while (!heap.isEmpty()) {
                long[] top = heap.poll();
                int node = (int) top[1];
                if (top[0] > dist[node]) continue;
                int cell = node / 4, door = node % 4, i = cell / n, j = cell % n;
                long[][] matrix = matrices.get(names[i].charAt(j));
                for (int other = 0; other < 4; other++) {
                    if (other != door && matrix[door][other] < INF) {
                        long nd = top[0] + matrix[door][other];
                        if (nd < dist[cell * 4 + other]) {
                            dist[cell * 4 + other] = nd;
                            heap.add(new long[]{nd, cell * 4 + other});
                        }
                    }
                }
                int ni = i + STEP[door][0], nj = j + STEP[door][1];
                if (ni >= 0 && ni < n && nj >= 0 && nj < n) {
                    int next = (ni * n + nj) * 4 + STEP[door][2];
                    if (top[0] + 1 < dist[next]) {
                        dist[next] = top[0] + 1;
                        heap.add(new long[]{top[0] + 1, next});
                    }
                }
            }
            for (int t = 0; t < 4; t++) result[s][t] = dist[ports[t] * 4 + doors[t]];
        }
        return result;
    }

    static long fewestSteps(ArrayList<String> data) {
        Map<Character, Room> rooms = parse(data);
        Map<Character, long[][]> matrices = new HashMap<>();
        rooms.forEach((name, room) -> matrices.put(name, leafMatrix(room.plan())));
        for (int level = 0; level <= EXPANSIONS; level++) {
            Map<Character, long[][]> next = new HashMap<>();
            rooms.forEach((name, room) -> next.put(name, compose(room.names(), matrices)));
            matrices.clear();
            matrices.putAll(next);
        }
        return matrices.get(START)[LEFT][RIGHT];
    }

    static void solution1(ArrayList<String> data) {
        long result = fewestSteps(data);
        System.out.println("PART-1:" + result);
    }

    static void solution2(ArrayList<String> data) {
        long result = 0;
        // 12-kunda 2-qism yo'q (yakuniy kun)
        System.out.println("PART-2:" + result);
    }
}
