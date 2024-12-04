package day3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.regex.*;
import java.util.ArrayList;
import java.util.List;

import static java.lang.Integer.parseInt;

public class Day3 {


    private static String taskInput;

    public Day3(String input) {
        taskInput = input;
    }

    public void solution() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(taskInput));
            String line;
            int sumPart1 = 0;
            int sumPart2 = 0;
            boolean enabled = true;
            while ((line = br.readLine()) != null) {
                String patternPart1 = "mul\\((\\d{1,3}),(\\d{1,3})\\)";
                Matcher matcherPart1 = matcherString(patternPart1,line);

                while (matcherPart1.find()){
                    int x = Integer.parseInt(matcherPart1.group(1));
                        int y = Integer.parseInt(matcherPart1.group(2));
                        int product = x * y;
                      sumPart1 += product;
                }

                String patternPart2 = "(mul\\((\\d{1,3}),(\\d{1,3})\\))|(do\\(\\))|(don't\\(\\))";
                Matcher matcherPart2 = matcherString(patternPart2,line);
                while (matcherPart2.find()){
                    String inst=matcherPart2.group(0);
                    if(inst.contains("don't()")){
                        enabled=false;
                    }else if(inst.contains("do()")){
                        enabled=true;
                    }else{
                        if(enabled) {

                            int x = Integer.parseInt(matcherPart2.group(2));
                            int y = Integer.parseInt(matcherPart2.group(3));
                            int product = x * y;
                            sumPart2 += product;
                        }
                    }
                }
            }

            System.out.println("Part1: " + sumPart1);

            System.out.println("Part2: " + sumPart2);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private  static Matcher matcherString(String pattern,String line){
        Pattern regex = Pattern.compile(pattern);
        return regex.matcher(line);
    }
}
