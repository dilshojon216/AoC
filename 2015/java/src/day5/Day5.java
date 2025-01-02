package day5;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public  class  Day5{
    private final String taskInput;
    public Day5(String input){
        this.taskInput=input;
    }

   static List<String> vowels = Arrays.asList("a", "e", "i", "o", "u");
    static  List<String> doubleLetters = IntStream.rangeClosed('a', 'z')
            .mapToObj(c -> "" + (char) c + (char) c)
            .toList();
    static  List<String> restrictedLetters = Arrays.asList("ab", "cd", "pq", "xy");
    public void  solution(){

        try {
            String  data = new String(Files.readAllBytes(new File(taskInput).toPath())).trim();
            List<String> dataGr= List.of(data.split("\n"));


            long sumPart1=dataGr.stream().filter(Day5::isNiceStringPart1).count();
            long sumPart2=dataGr.stream().filter(Day5::isNiceStringPart2).count();

            System.out.println("Part 1 : " + sumPart1);

            System.out.println("Part 2 : " + sumPart2);



        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
    private static boolean isNiceStringPart2(String str) {
        return isContainPair(str) && isContainRepeatLetter(str);
    }

    private static boolean isNiceStringPart1(String str) {
        return isContainThreeVowels(str) &&
                isContainDoubleLetter(str) &&
                !isContainRestrictedLetters(str);
    }

    private static boolean isContainPair(String str) {
        Pattern pattern = Pattern.compile("([a-z][a-z]).*\\1");
        return pattern.matcher(str).find();
    }

    private static boolean isContainRepeatLetter(String str) {
        Pattern pattern = Pattern.compile("([a-z]).\\1");
        return pattern.matcher(str).find();
    }
    private static boolean isContainDoubleLetter(String str) {
        return doubleLetters.stream()
                .anyMatch(str::contains);
    }

    private static boolean isContainRestrictedLetters(String str) {
        return restrictedLetters.stream()
                .anyMatch(str::contains);
    }


    private static boolean isContainThreeVowels(String str) {
        long vowelsCount = str.chars()
                .filter(c -> vowels.contains(String.valueOf((char) c)))
                .count();
        return vowelsCount >= 3;
    }

}