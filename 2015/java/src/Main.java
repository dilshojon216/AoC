import day1.Day1;
import day2.Day2;
import day3.Day3;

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
            switch (numberTask){
                case 1:
                    var da1=new Day1(mainPath+"input"+numberTask+".txt");
                     da1.solution();
                    break;
                case 2:
                    var da2=new Day2(mainPath+"input"+numberTask+".txt");
                      da2.solution();
                    break;
                case 3:
                    var da3=new Day3(mainPath+"input"+numberTask+".txt");
                    da3.solution();
                default:
                    System.out.println("AoC issues are only for 25 days");
            }
        }catch (NumberFormatException e){
            System.out.println("Just enter an integer between 1-25)");
        }

    }
}