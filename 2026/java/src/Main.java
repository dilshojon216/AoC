import day1.Day1;
import day2.Day2;
import day3.Day3;
import day4.Day4;
import day5.Day5;
import day6.Day6;
import day7.Day7;
import day8.Day8;
import day9.Day9;
import day10.Day10;
import day11.Day11;
import day12.Day12;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String mainPath = "src/inputs/";
        System.out.println("AOC 2026");
        System.out.println("Select the desired day!");
        System.out.println("(Just enter an integer between 1-12)");
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        long startTime = System.nanoTime();

        try {
            int numberTask = Integer.parseInt(name.trim());
            String input = mainPath + "input" + numberTask + ".txt";
            switch (numberTask) {
                case 1 -> new Day1(input).solution();
                case 2 -> new Day2(input).solution();
                case 3 -> new Day3(input).solution();
                case 4 -> new Day4(input).solution();
                case 5 -> new Day5(input).solution();
                case 6 -> new Day6(input).solution();
                case 7 -> new Day7(input).solution();
                case 8 -> new Day8(input).solution();
                case 9 -> new Day9(input).solution();
                case 10 -> new Day10(input).solution();
                case 11 -> new Day11(input).solution();
                case 12 -> new Day12(input).solution();
                default -> System.out.println("AoC issues are only for 12 days");
            }
            long endTime = System.nanoTime();
            long durationInMillis = (endTime - startTime) / 1_000_000;
            System.out.println("Runtime: " + durationInMillis + " ms");
        } catch (NumberFormatException e) {
            System.out.println("Just enter an integer between 1-12");
        }
    }
}
