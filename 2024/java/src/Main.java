import day1.Day1;
import day2.Day2;
import day3.Day3;
import  day4.Day4;
import day5.Day5;
import  day6.Day6;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String mainPath="src/inputs/";
        System.out.println("AOC 2024");
        System.out.println("Select the desired day!");
        System.out.println("(Just enter an integer between 1-25)");
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        long startTime = System.nanoTime();

        try {
            int numberTask=Integer.parseInt(name);
            switch (numberTask){
                case 1:
                    var day1=new Day1(mainPath+ "input" +numberTask+".txt");
                    day1.solution();
                    break;
                case 2:
                    var day2=new Day2(mainPath+ "input" +numberTask+".txt");
                    day2.solution();
                    break;
                case 3:
                    var day3=new Day3(mainPath+ "input" +numberTask+".txt");
                    day3.solution();
                    break;
                case 4:
                    var day4=new Day4(mainPath+ "input" +numberTask+".txt");
                    day4.solution();
                    break;
                case 5:
                    var day5=new Day5(mainPath+ "input" +numberTask+".txt");
                    day5.solution();
                    break;
                case 6:
                    var day6=new Day6(mainPath+ "input" +numberTask+".txt");
                    day6.solution();
                    break;
                default:
                    System.out.println("AoC issues are only for 25 days");
            }
            long endTime = System.nanoTime();
            long durationInMillis = (endTime - startTime) / 1_000_000;
            System.out.println("Runtime: " + durationInMillis + " ms");
        }catch (NumberFormatException e){
            System.out.println("Just enter an integer between 1-25)");
        }

    }
}