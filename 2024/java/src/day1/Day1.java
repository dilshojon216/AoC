package day1;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;


import static java.lang.Integer.parseInt;

public class Day1 {
    private static String taskInput;
    public Day1(String input){
        taskInput=input;
    }
    public void solution(){

        try {
            solution1();
            solution2();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
    static   void  solution1(){
        try {
            BufferedReader br  = new BufferedReader(new FileReader(taskInput));
            ArrayList<Integer> leftNumbers = new ArrayList<>();
            ArrayList<Integer> rightNumbers = new ArrayList<>();
            String line;
            while ((line = br.readLine()) != null){
               String[] numbers= line.split("   ");
                leftNumbers.add(parseInt(numbers[0]));
                rightNumbers.add(parseInt(numbers[1]));

            }
            Collections.sort(leftNumbers);
            Collections.sort(rightNumbers);
            int sum=0;
            for (int i = 0; i < leftNumbers.size(); i++) {
                sum+=Math.abs(leftNumbers.get(i)-rightNumbers.get(i));
            }

            System.out.println(sum);


        }  catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    static   void  solution2(){
        try {
            BufferedReader br  = new BufferedReader(new FileReader(taskInput));
            ArrayList<Integer> leftNumbers = new ArrayList<>();
            ArrayList<Integer> rightNumbers = new ArrayList<>();
            String line;
            while ((line = br.readLine()) != null){
                String[] numbers= line.split("   ");
                leftNumbers.add(parseInt(numbers[0]));
                rightNumbers.add(parseInt(numbers[1]));

            }
            Collections.sort(leftNumbers);
            Collections.sort(rightNumbers);
            int sum=0;
            for (int i = 0; i < leftNumbers.size(); i++) {
                int cout=0;
                for (Integer rightNumber : rightNumbers) {
                    if (Objects.equals(leftNumbers.get(i), rightNumber)) {
                        cout++;
                    }
                }
                sum+=leftNumbers.get(i)*cout;
            }

            System.out.println(sum);


        }  catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
