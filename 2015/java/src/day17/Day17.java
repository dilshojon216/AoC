package day17;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Arrays;

public class Day17 {
    private static final int EGGNOG = 150;

    private final String taskInput;

    public Day17(String input) {
        this.taskInput = input;
    }

    public void solution() {
        try {
            String data = new String(Files.readAllBytes(new File(taskInput).toPath())).trim();
            int[] sizes = Arrays.stream(data.split("\\s+")).mapToInt(Integer::parseInt).toArray();
            System.out.println("Part 1: " + count(sizes, 0, EGGNOG));
            System.out.println("Part 2: " + part2(sizes, EGGNOG));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // i-idishdan boshlab "left" litrni aynan to'ldiradigan kombinatsiyalar soni.
    // Har bir idish uchun ikki tanlov: olamiz yoki olmaymiz (bir xil o'lchamlilar ham alohida idish).
    static int count(int[] sizes, int i, int left) {
        if (left == 0) return 1;
        if (left < 0 || i == sizes.length) return 0;
        return count(sizes, i + 1, left - sizes[i]) + count(sizes, i + 1, left);
    }

    // Xuddi shu qidiruv, lekin topilgan har bir yo'l nechta idish ishlatganiga qarab sanaladi:
    // ways[k] = aynan k ta idish bilan to'ldirish usullari soni
    static void countBySize(int[] sizes, int i, int left, int used, int[] ways) {
        if (left == 0) { ways[used]++; return; }
        if (left < 0 || i == sizes.length) return;
        countBySize(sizes, i + 1, left - sizes[i], used + 1, ways);
        countBySize(sizes, i + 1, left, used, ways);
    }

    // Eng kam idish soni uchun usullar soni: ways dagi birinchi noldan farqli qiymat
    static int part2(int[] sizes, int total) {
        int[] ways = new int[sizes.length + 1];
        countBySize(sizes, 0, total, 0, ways);
        for (int w : ways) if (w > 0) return w;
        return 0;
    }
}
