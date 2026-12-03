import day3.Day3;

import java.lang.reflect.Method;
import java.util.List;

/** 2025-yil yechimlarini shartdagi misollarda tekshiradi. */
public class Examples2025 {
    public static void main(String[] args) throws Exception {
        List<String> banks = List.of("987654321111111", "811111111111119", "234234234234278", "818181911112111");
        Method total = Day3.class.getDeclaredMethod("total", List.class, int.class);
        total.setAccessible(true);
        check("2025 day3 part1", 357L, total.invoke(null, banks, 2));
        check("2025 day3 part2", 3121910778619L, total.invoke(null, banks, 12));
    }

    static void check(String name, Object expected, Object actual) {
        if (!expected.equals(actual))
            throw new AssertionError(name + ": kutilgan " + expected + ", chiqdi " + actual);
        System.out.println("ok " + name);
    }
}
