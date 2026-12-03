import day1.Day1;
import day10.Day10;
import day11.Day11;
import day12.Day12;
import day13.Day13;
import day14.Day14;
import day15.Day15;
import day16.Day16;
import day17.Day17;
import day18.Day18;
import day19.Day19;
import day20.Day20;
import day21.Day21;
import day22.Day22;
import day23.Day23;
import day24.Day24;
import day25.Day25;
import day2.Day2;
import day3.Day3;
import day4.Day4;
import day5.Day5;
import day6.Day6;
import day7.Day7;
import day8.Day8;
import day9.Day9;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String mainPath="src/inputs/";
        System.out.println("AOC 2015");
        System.out.println("Select the desired day!");
        System.out.println("(Just enter an integer between 1-25)");
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        try {
            int numberTask=Integer.parseInt(name);
            String inputPath=mainPath+"input"+numberTask+".txt";
            switch (numberTask){
                case 1:
                    var da1=new Day1(inputPath);
                     da1.solution();
                    break;
                case 2:
                    var da2=new Day2(inputPath);
                      da2.solution();
                    break;
                case 3:
                    var da3=new Day3(inputPath);
                    da3.solution();
                    break;
                case 4:
                    var da4=new Day4("bgvyzdsv");
                    da4.solution();
                    break;
                case 5:
                    var da5=new Day5(inputPath);
                    da5.solution();
                    break;
                case 6:
                    var da6=new Day6(inputPath);
                    da6.solution();
                    break;
                case 7:
                    var day7=new Day7(inputPath);
                    day7.solution();
                    break;
                case 8:
                    var day8=new Day8(inputPath);
                    day8.solution();
                    break;
                case 9:
                    var day9=new Day9(inputPath);
                    day9.solution();
                    break;
                case 10:
                    var day10=new Day10("1321131112");
                    day10.solution();
                    break;
                case 11:
                    var day11=new Day11("vzbxkghb");
                    day11.solution();
                    break;
                case 12:
                    var day12=new Day12(inputPath);
                    day12.solution();
                    break;
                case 13:
                    var day13=new Day13(inputPath);
                    day13.solution();
                    break;
                case 14:
                    var day14=new Day14(inputPath);
                    day14.solution();
                    break;
                case 15:
                    var day15=new Day15(inputPath);
                    day15.solution();
                    break;
                case 16:
                    var day16=new Day16(inputPath);
                    day16.solution();
                    break;
                case 17:
                    var day17=new Day17(inputPath);
                    day17.solution();
                    break;
                case 18:
                    var day18=new Day18(inputPath);
                    day18.solution();
                    break;
                case 19:
                    var day19=new Day19(inputPath);
                    day19.solution();
                    break;
                case 20:
                    var day20=new Day20(inputPath);
                    day20.solution();
                    break;
                case 21:
                    var day21=new Day21(inputPath);
                    day21.solution();
                    break;
                case 22:
                    var day22=new Day22(inputPath);
                    day22.solution();
                    break;
                case 23:
                    var day23=new Day23(inputPath);
                    day23.solution();
                    break;
                case 24:
                    var day24=new Day24(inputPath);
                    day24.solution();
                    break;
                case 25:
                    var day25=new Day25(inputPath);
                    day25.solution();
                    break;
                default:
                    System.out.println("AoC issues are only for 25 days");
            }
        }catch (NumberFormatException e){
            System.out.println("Just enter an integer between 1-25)");
        }

    }
}