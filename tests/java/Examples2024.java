import day6.Day6;

import java.lang.reflect.Method;

/** 2024-yil yechimlarini shartdagi misollarda tekshiradi. */
public class Examples2024 {
    public static void main(String[] args) throws Exception {
        String map = String.join("\n", "....#.....", ".........#", "..........", "..#.......", ".......#..",
                "..........", ".#..^.....", "........#.", "#.........", "......#...");
        Method parse = method("parse", String.class);
        Method part1 = method("part1", char[][].class);
        Method part2 = method("part2", char[][].class);
        Object grid = parse.invoke(null, map);
        check("2024 day6 part1", 41, part1.invoke(null, grid));
        check("2024 day6 part2", 6, part2.invoke(null, grid));
    }

    private static Method method(String name, Class<?>... types) throws Exception {
        Method m = Day6.class.getDeclaredMethod(name, types);
        m.setAccessible(true);
        return m;
    }

    static void check(String name, Object expected, Object actual) {
        if (!expected.toString().equals(actual.toString()))
            throw new AssertionError(name + ": kutilgan " + expected + ", chiqdi " + actual);
        System.out.println("ok " + name);
    }
}
