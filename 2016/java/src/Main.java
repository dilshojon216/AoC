import day1.Day1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("AOC 2016");
        System.out.println("Select the desired day!");
        int day = Integer.parseInt(new Scanner(System.in).nextLine().trim());
        String inputPath = "src/inputs/input" + day + ".txt";
        switch (day) {
            case 1 -> new Day1(inputPath).solution();
            default -> System.out.println("Day " + day + " hali yechilmagan");
        }
    }
}
