package day9;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayDeque;
import java.util.ArrayList;

public class Day9 {
    private final String taskInput;

    public Day9(String input) {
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

    // yo'nalishlar: 0=yuqori, 1=past, 2=chap, 3=o'ng; qarama-qarshisi = i ^ 1
    private static final int[] DR = {-1, 1, 0, 0};
    private static final int[] DC = {0, 0, -1, 1};
    private static final String SHAPES = "|-F7LJ";
    // har bir shaklning ulanish bitlari (U=1, D=2, L=4, R=8) va bosib chiqarish vaqti
    private static final int[] MASK = {3, 12, 10, 6, 9, 5};
    private static final int[] COST = {2, 3, 5, 7, 11, 13};

    static int mask(char ch) {
        int k = SHAPES.indexOf(ch);
        return k < 0 ? 0 : MASK[k];
    }

    // Shakl qo'shnilar bilan ziddiyatga kirmaydimi?
    static boolean fits(char[][] grid, int r, int c, int mask) {
        for (int d = 0; d < 4; d++) {
            int nr = r + DR[d], nc = c + DC[d];
            boolean inside = nr >= 0 && nr < grid.length && nc >= 0 && nc < grid[0].length;
            char near = inside ? grid[nr][nc] : '#';
            boolean wants = (mask & (1 << d)) != 0;
            boolean nearLinks = (mask(near) & (1 << (d ^ 1))) != 0;
            if (wants) {
                // chetga yoki to'siqqa ulanib bo'lmaydi; ma'lum qo'shni ham bizga ulanishi kerak
                if (near == '#' || (near != '.' && !nearLinks)) return false;
            } else if (nearLinks) {
                // qo'shni bizga ulanyapti, lekin biz unga ulanmaymiz
                return false;
            }
        }
        return true;
    }

    // Faqat bitta shaklga to'g'ri keladigan '.' katakchalarni to'ldiradi
    static char[][] deduce(ArrayList<String> data) {
        ArrayList<char[]> rows = new ArrayList<>();
        for (String line : data) if (!line.isEmpty()) rows.add(line.toCharArray());
        char[][] grid = rows.toArray(new char[0][]);
        int h = grid.length, w = grid[0].length;
        boolean[][] queued = new boolean[h][w];
        ArrayDeque<int[]> queue = new ArrayDeque<>();
        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {
                if (grid[r][c] == '.') {
                    queue.add(new int[]{r, c});
                    queued[r][c] = true;
                }
            }
        }
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int r = cell[0], c = cell[1];
            queued[r][c] = false;
            if (grid[r][c] != '.') continue;
            int found = -1, count = 0;
            for (int k = 0; k < SHAPES.length(); k++) {
                if (fits(grid, r, c, MASK[k])) {
                    found = k;
                    count++;
                }
            }
            if (count != 1) continue;
            grid[r][c] = SHAPES.charAt(found);
            // bu katak o'zgardi: noaniq qo'shnilar yangi ma'lumot oladi
            for (int d = 0; d < 4; d++) {
                int nr = r + DR[d], nc = c + DC[d];
                if (nr >= 0 && nr < h && nc >= 0 && nc < w && grid[nr][nc] == '.' && !queued[nr][nc]) {
                    queued[nr][nc] = true;
                    queue.add(new int[]{nr, nc});
                }
            }
        }
        return grid;
    }

    static long printTime(char[][] grid) {
        long total = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[r].length; c++) {
                int k = SHAPES.indexOf(grid[r][c]);
                // holat koeffitsiyenti: 1 + qator + 1000 * ustun
                if (k >= 0) total += (long) COST[k] * (1 + r + 1000L * c);
            }
        }
        return total;
    }

    static void solution1(ArrayList<String> data) {
        System.out.println("PART-1:" + printTime(deduce(data)));
    }

    // --- 2-qism: barcha simlar bitta yopiq halqa bo'lishi kerak ---
    // Katak holati: ruxsat etilgan ulanishlar to'plami. Ulanish — 4 bitli son
    // (1=yuqori, 2=past, 4=chap, 8=o'ng); to'plam esa 16 bitli son (m-bit = m ruxsat).
    private static final int[] WITH = {0xAAAA, 0xCCCC, 0xF0F0, 0xFF00};    // d tomonga ulanadiganlar
    private static final int[] WITHOUT = {0x5555, 0x3333, 0x0F0F, 0x00FF}; // d tomonga ulanmaydiganlar
    private static final int EVERY_SHAPE = (1 << 3) | (1 << 12) | (1 << 10) | (1 << 6) | (1 << 9) | (1 << 5);

    static int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    static boolean forced(int[] dom, int i, int d) {
        return (dom[i] & WITHOUT[d]) == 0;
    }

    // Qo'shnilar bilan kelishmaydigan holatlarni olib tashlaydi (to'xtaguncha)
    static void agree(int[] dom, int[] off, ArrayDeque<Integer> queue, boolean[] queued) {
        while (!queue.isEmpty()) {
            int i = queue.poll();
            queued[i] = false;
            int next = dom[i];
            for (int d = 0; d < 4; d++) {
                int near = dom[i + off[d]];
                int ok = 0;
                if ((near & WITH[d ^ 1]) != 0) ok |= WITH[d];
                if ((near & WITHOUT[d ^ 1]) != 0) ok |= WITHOUT[d];
                next &= ok;
            }
            if (next == 0) throw new IllegalStateException("ziddiyat: halqa yo'q");
            if (next != dom[i]) {
                dom[i] = next;
                for (int d = 0; d < 4; d++) {
                    int j = i + off[d];
                    if (dom[j] != 1 && !queued[j]) {
                        queued[j] = true;
                        queue.add(j);
                    }
                }
            }
        }
    }

    // Ikki uchi yonma-yon turgan yo'lni ulab bo'lmaydi: bu halqani barcha kataklar kirmay yopadi.
    // Atrofdagi to'siq qatlami tufayli chekka alohida tekshirilmaydi.
    static long repairedTime(ArrayList<String> data) {
        ArrayList<String> rows = new ArrayList<>();
        for (String line : data) if (!line.isEmpty()) rows.add(line);
        int height = rows.size(), width = rows.get(0).length(), stride = width + 2;
        int[] off = {-stride, stride, -1, 1}; // yuqori, past, chap, o'ng; qarama-qarshisi = d ^ 1
        int[] dom = new int[(height + 2) * stride];
        java.util.Arrays.fill(dom, 1); // 1 = faqat "hech qayoqqa ulanmaydi" (to'siq)
        ArrayList<Integer> cells = new ArrayList<>();
        for (int r = 0; r < height; r++) {
            for (int c = 0; c < width; c++) {
                char ch = rows.get(r).charAt(c);
                int i = (r + 1) * stride + c + 1;
                if (ch == '#') continue;
                int k = SHAPES.indexOf(ch);
                dom[i] = ch == '.' ? EVERY_SHAPE : 1 << MASK[k];
                cells.add(i);
            }
        }
        boolean[] queued = new boolean[dom.length];
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        for (int i : cells) {
            queue.add(i);
            queued[i] = true;
        }
        int[] parent = new int[dom.length], size = new int[dom.length];
        int[] endCount = new int[dom.length], endA = new int[dom.length], endB = new int[dom.length];
        while (true) {
            agree(dom, off, queue, queued);
            // aniq ulanishlardan yo'llar (komponentalar) yig'iladi
            for (int i = 0; i < dom.length; i++) {
                parent[i] = i;
                size[i] = 1;
                endCount[i] = 0;
            }
            for (int i : cells) {
                for (int d = 1; d < 4; d += 2) { // past va o'ng: har bir ulanish bir marta
                    if (!forced(dom, i, d)) continue;
                    int a = find(parent, i), b = find(parent, i + off[d]);
                    if (a != b) {
                        parent[a] = b;
                        size[b] += size[a];
                    } else if (size[a] != cells.size()) {
                        throw new IllegalStateException("ziddiyat: barcha katakni qamramagan halqa");
                    }
                }
            }
            for (int i : cells) {
                int links = 0;
                for (int d = 0; d < 4; d++) if (forced(dom, i, d)) links++;
                if (links != 1) continue;
                int root = find(parent, i);
                if (endCount[root]++ == 0) endA[root] = i;
                else endB[root] = i;
            }
            for (int i : cells) {
                int root = find(parent, i);
                if (root != i || endCount[root] != 2 || size[root] >= cells.size()) continue;
                int first = endA[root];
                for (int d = 0; d < 4; d++) {
                    if (first + off[d] == endB[root] && !forced(dom, first, d) && (dom[first] & WITH[d]) != 0) {
                        dom[first] &= WITHOUT[d]; // uchlarni ulamaymiz
                        for (int o : off) {
                            if (dom[first + o] != 1 && !queued[first + o]) {
                                queued[first + o] = true;
                                queue.add(first + o);
                            }
                        }
                    }
                }
            }
            if (queue.isEmpty()) break;
        }
        long total = 0;
        for (int i : cells) {
            if (Integer.bitCount(dom[i]) != 1) throw new IllegalStateException("yechim bir qiymatli emas");
            int link = Integer.numberOfTrailingZeros(dom[i]);
            int r = i / stride - 1, c = i % stride - 1;
            for (int k = 0; k < MASK.length; k++) {
                // holat koeffitsiyenti: 1 + qator + 1000 * ustun
                if (MASK[k] == link) total += (long) COST[k] * (1 + r + 1000L * c);
            }
        }
        return total;
    }

    static void solution2(ArrayList<String> data) {
        System.out.println("PART-2:" + repairedTime(data));
    }
}
