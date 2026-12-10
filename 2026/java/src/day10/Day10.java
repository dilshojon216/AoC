package day10;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Day10 {
    private final String taskInput;

    public Day10(String input) {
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

    // bo'sh qatorlar bilan ajratilgan hududlar
    static List<List<String>> regions(List<String> data) {
        List<List<String>> result = new ArrayList<>();
        List<String> block = new ArrayList<>();
        for (String line : data) {
            if (!line.isBlank()) {
                block.add(line);
            } else if (!block.isEmpty()) {
                result.add(block);
                block = new ArrayList<>();
            }
        }
        if (!block.isEmpty()) result.add(block);
        return result;
    }

    static final int FAR = 1_000_000_000;

    // BFS: robotdan har bir katakkacha qadamlar (# — kristall)
    static int[] distances(List<String> grid, int width, int start) {
        int[] dist = new int[grid.size() * width];
        Arrays.fill(dist, FAR);
        dist[start] = 0;
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.add(start);
        int[] steps = {-width, width, -1, 1};
        while (!queue.isEmpty()) {
            int cur = queue.poll();
            for (int s : steps) {
                int next = cur + s;
                if (grid.get(next / width).charAt(next % width) != '#' && dist[next] == FAR) {
                    dist[next] = dist[cur] + 1;
                    queue.add(next);
                }
            }
        }
        return dist;
    }

    // har bir robotni alohida panohga: eng arzon juftlash (bitmask DP)
    static long fewestMoves(List<String> grid) {
        int width = grid.get(0).length();
        List<Integer> robots = new ArrayList<>(), shelters = new ArrayList<>();
        for (int r = 0; r < grid.size(); r++) {
            for (int c = 0; c < width; c++) {
                char ch = grid.get(r).charAt(c);
                if (ch == '@') robots.add(r * width + c);
                if (ch == 'S') shelters.add(r * width + c);
            }
        }
        int n = shelters.size();
        int[][] cost = new int[robots.size()][n];
        for (int i = 0; i < robots.size(); i++) {
            int[] dist = distances(grid, width, robots.get(i));
            for (int j = 0; j < n; j++) cost[i][j] = dist[shelters.get(j)];
        }
        int[] best = new int[1 << n];
        Arrays.fill(best, FAR);
        best[0] = 0;
        int answer = FAR;
        for (int mask = 0; mask < 1 << n; mask++) {
            int i = Integer.bitCount(mask);
            if (best[mask] == FAR) continue;
            if (i == robots.size()) {
                answer = Math.min(answer, best[mask]);
                continue;
            }
            for (int j = 0; j < n; j++) {
                if ((mask >> j & 1) == 0) {
                    best[mask | 1 << j] = Math.min(best[mask | 1 << j], best[mask] + cost[i][j]);
                }
            }
        }
        return answer;
    }

    static void solution1(ArrayList<String> data) {
        long result = 1;
        for (List<String> grid : regions(data)) result *= fewestMoves(grid);
        System.out.println("PART-1:" + result);
    }

    // ---------- 2-qism: umumiy buyruq (broadcast) ----------
    // Bo'lma: katak -> 4 yo'nalishdagi keyingi katak (devor bo'lsa joyida qoladi)
    record Room(int[][] moves, boolean[] shelter, int start) {}

    static Room room(List<String> grid, int width, int robot) {
        int[] dist = distances(grid, width, robot);
        int[] index = new int[dist.length];
        List<Integer> cells = new ArrayList<>();
        for (int i = 0; i < dist.length; i++) {
            if (dist[i] < FAR) {
                index[i] = cells.size();
                cells.add(i);
            }
        }
        int n = cells.size();
        int[] steps = {-width, width, -1, 1};
        int[][] moves = new int[4][n];
        boolean[] shelter = new boolean[n];
        for (int i = 0; i < n; i++) {
            int cell = cells.get(i);
            shelter[i] = grid.get(cell / width).charAt(cell % width) == 'S';
            for (int d = 0; d < 4; d++) {
                int next = cell + steps[d];
                moves[d][i] = dist[next] < FAR ? index[next] : i;
            }
        }
        return new Room(moves, shelter, index[robot]);
    }

    // ikki robot birga: (x, y) dan ikkalasi panohda bo'lguncha eng kam buyruq (maqsaddan orqaga BFS)
    static int[] pairDistance(Room a, Room b) {
        int na = a.shelter.length, nb = b.shelter.length;
        List<List<List<Integer>>> fromA = new ArrayList<>(), fromB = new ArrayList<>();
        for (int d = 0; d < 4; d++) {
            List<List<Integer>> la = new ArrayList<>(), lb = new ArrayList<>();
            for (int x = 0; x < na; x++) la.add(new ArrayList<>());
            for (int y = 0; y < nb; y++) lb.add(new ArrayList<>());
            for (int x = 0; x < na; x++) la.get(a.moves[d][x]).add(x);
            for (int y = 0; y < nb; y++) lb.get(b.moves[d][y]).add(y);
            fromA.add(la);
            fromB.add(lb);
        }
        int[] dist = new int[na * nb];
        Arrays.fill(dist, -1);
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        for (int x = 0; x < na; x++) {
            for (int y = 0; y < nb; y++) {
                if (a.shelter[x] && b.shelter[y]) {
                    dist[x * nb + y] = 0;
                    queue.add(x * nb + y);
                }
            }
        }
        while (!queue.isEmpty()) {
            int state = queue.poll();
            int x = state / nb, y = state % nb;
            for (int d = 0; d < 4; d++) {
                for (int px : fromA.get(d).get(x)) {
                    for (int py : fromB.get(d).get(y)) {
                        int prev = px * nb + py;
                        if (dist[prev] < 0) {
                            dist[prev] = dist[state] + 1;
                            queue.add(prev);
                        }
                    }
                }
            }
        }
        return dist;
    }

    // A*: holat — robotlar o'rni (aralash asosli son); baho — juftliklar masofasining eng kattasi
    static int broadcastMoves(List<String> grid) {
        int width = grid.get(0).length();
        List<Room> rooms = new ArrayList<>();
        for (int r = 0; r < grid.size(); r++) {
            for (int c = 0; c < width; c++) {
                if (grid.get(r).charAt(c) == '@') rooms.add(room(grid, width, r * width + c));
            }
        }
        int k = rooms.size();
        List<int[]> pairs = new ArrayList<>();
        for (int i = 0; i < k; i++) for (int j = i + 1; j < k; j++) pairs.add(new int[]{i, j});
        if (pairs.isEmpty()) pairs.add(new int[]{0, 0});
        List<int[]> tables = new ArrayList<>();
        for (int[] p : pairs) tables.add(pairDistance(rooms.get(p[0]), rooms.get(p[1])));
        long[] radix = new long[k];
        long mul = 1;
        for (int i = 0; i < k; i++) {
            radix[i] = mul;
            mul *= rooms.get(i).shelter.length;
        }

        int[] state = new int[k];
        java.util.function.ToIntFunction<int[]> estimate = st -> {
            int best = 0;
            for (int t = 0; t < pairs.size(); t++) {
                int i = pairs.get(t)[0], j = pairs.get(t)[1];
                best = Math.max(best, tables.get(t)[st[i] * rooms.get(j).shelter.length + st[j]]);
            }
            return best;
        };
        HashMap<Long, Integer> cost = new HashMap<>();
        List<List<Long>> buckets = new ArrayList<>();
        long startKey = 0;
        for (int i = 0; i < k; i++) {
            state[i] = rooms.get(i).start;
            startKey += state[i] * radix[i];
        }
        int f = estimate.applyAsInt(state);
        for (int i = 0; i <= f; i++) buckets.add(new ArrayList<>());
        buckets.get(f).add(startKey);
        cost.put(startKey, 0);
        int[] next = new int[k];
        while (true) {
            while (buckets.get(f).isEmpty()) f++;
            List<Long> bucket = buckets.get(f);
            long key = bucket.remove(bucket.size() - 1);
            for (int i = 0; i < k; i++) state[i] = (int) (key / radix[i] % rooms.get(i).shelter.length);
            int g = cost.get(key), h = estimate.applyAsInt(state);
            if (g + h != f) continue; // eskirgan yozuv
            if (h == 0) return g;
            for (int d = 0; d < 4; d++) {
                long nextKey = 0;
                for (int i = 0; i < k; i++) {
                    next[i] = rooms.get(i).moves[d][state[i]];
                    nextKey += next[i] * radix[i];
                }
                if (g + 1 < cost.getOrDefault(nextKey, Integer.MAX_VALUE)) {
                    cost.put(nextKey, g + 1);
                    int nf = g + 1 + estimate.applyAsInt(next);
                    while (buckets.size() <= nf) buckets.add(new ArrayList<>());
                    buckets.get(nf).add(nextKey);
                }
            }
        }
    }

    static void solution2(ArrayList<String> data) {
        long result = 1;
        for (List<String> grid : regions(data)) result *= broadcastMoves(grid);
        System.out.println("PART-2:" + result);
    }
}
