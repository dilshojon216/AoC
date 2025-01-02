package day10;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public  class Day10{
    private final String taskInput;
    public Day10(String input){
        this.taskInput=input;
    }
    private static final Pattern FIND_REPETITIONS_REGEX = Pattern.compile("(\\d)\\1*");
    public void solution(){

        String resultAnswerPartOne=taskInput;
        for (int i = 0; i < 40; i++) {
            resultAnswerPartOne=lookAndSay(resultAnswerPartOne);
        }
        System.out.println("Part 1: "+ resultAnswerPartOne.length());


        String resultAnswerPartTwo=resultAnswerPartOne;
        for (int i = 0; i < 10; i++) {
            resultAnswerPartTwo=lookAndSay(resultAnswerPartTwo);
            System.out.println(i);
        }
        System.out.println("Part 2: "+ resultAnswerPartTwo.length());


    }

    String lookAndSay(String text){
        String result="";
        Matcher matcher = FIND_REPETITIONS_REGEX.matcher(text);
        while (matcher.find()) {
            String match = matcher.group(); // The full repeated sequence
            String digit = matcher.group(1); // The digit being repeated
            result =result + match.length()+digit;
        }

        return  result;
    }



}