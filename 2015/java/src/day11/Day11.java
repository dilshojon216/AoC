package day11;

import java.util.regex.Pattern;

public class Day11 {
    private final String taskInput;

    public Day11(String input){
        this.taskInput=input;
    }

    public void solution(){
        String resultPartOne = taskInput;


        while (isValidPassword(resultPartOne)) {
            resultPartOne = incrementString(resultPartOne);
        }

        System.out.println("Part 1: " + resultPartOne);

        String resultPartTwo=incrementString(resultPartOne);;

        while (isValidPassword(resultPartTwo)) {
            resultPartTwo = incrementString(resultPartTwo);
        }
        System.out.println("Part 2: " + resultPartTwo);
    }

    static boolean isValidPassword(String string) {
        return !isContainStraightIncreasingSymbols(string)
                || isContainRestrictedSymbols(string)
                || !isContainPairs(string);
    }

    static char incrementChar(char c) {
        return c == 'z' ? 'a' : (char) (c + 1);
    }

    String incrementString(String string) {
        char lastChar = string.charAt(string.length() - 1);
        char nextChar = incrementChar(lastChar);

        if (nextChar == 'a') {
            return string.length() > 1
                    ? incrementString(string.substring(0, string.length() - 1)) + "a"
                    : "a"; // If the string is exhausted, wrap around
        }

        return string.substring(0, string.length() - 1) + nextChar;
    }


    static boolean isContainStraightIncreasingSymbols(String string) {
        char[] chars = string.toCharArray();
        for (int i = 0; i < chars.length - 2; i++) {
            if (chars[i] + 1 == chars[i + 1] && chars[i + 1] + 1 == chars[i + 2]) {
                return true;
            }
        }
        return false;
    }

    static boolean isContainRestrictedSymbols(String string) {
        return Pattern.compile("[iol]").matcher(string).find();
    }

    static boolean isContainPairs(String string) {
        return Pattern.compile("(\\w)\\1.*(\\w)\\2").matcher(string).find();
    }
}