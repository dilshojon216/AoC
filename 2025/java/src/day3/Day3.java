package day3;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import static java.lang.Integer.parseInt;

public class Day3 {

    private static String taskInput;

    public Day3(String input) {
        taskInput = input;
    }


    public void solution() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(taskInput));
            solution1(br);

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

    }

    private  static void solution1( BufferedReader br){
        try {
            long sum = 0;
            String line;

            while ((line = br.readLine()) != null) {

                int firstMax = 0;
                int secondMax = 0;

                for (char c : line.toCharArray()) {
                    int d = c - '0';

                    if (d > firstMax) {
                        secondMax = firstMax;
                        firstMax = d;
                    } else if (d > secondMax) {
                        secondMax = d;
                    }
                }

                int maxNumber = firstMax * 10 + secondMax;
                sum += maxNumber;

                System.out.println("max -> " + maxNumber);
            }

            System.out.println("Natija: " + sum);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    private  static  void solution2(BufferedReader br){
        long sum=0;
        String line;
        try {
            while ((line = br.readLine()) != null) {

            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
