package day1;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import static java.lang.Integer.parseInt;

public class Day1 {
    private static String taskInput;

    public Day1(String input) {
        taskInput = input;


    }

    public void solution() {

        try {
            BufferedReader br = new BufferedReader(new FileReader(taskInput));
            ArrayList<String> data = new ArrayList<>();
            String line;
            while ((line = br.readLine()) != null) {

                data.add(line);
            }
            solution1(data);
            solution2(data);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    static void solution1(ArrayList<String> data) {
        int count = 0;
        int startPos = 50;
        for (String line : data) {
            char firstElement = line.charAt(0);
            int value = parseInt(line.substring(1));
            //            System.out.println(firstElement+"->"+value);
            if (firstElement == 'L') {
                startPos -= value;
            } else if (firstElement == 'R') {
                startPos += value;
            }
            startPos = ((startPos % 100) + 100) % 100;

            if (startPos == 0) count++;
            //            System.out.println("count->"+count);
        }
        System.out.println("PART-1:" + count);
    }

    static void solution2(ArrayList<String> data) {
        int count = 0;
        int startPos = 50;

        for (String line : data) {
            char firstElement = line.charAt(0);
            int value = parseInt(line.substring(1));

            count += value / 100;  // Har 100 ta click uchun 1 marta
            int qoldiq = value % 100;

            if (firstElement == 'L') {
                // TO'G'RI: <= ishlatish kerak
                if (startPos > 0 && startPos <= qoldiq) {
                    count++;
                }
                startPos -= value;

            } else if (firstElement == 'R') {
                // TO'G'RI: startPos > 0 keraksiz, lekin zarar ham bermaydi
                if ((startPos + qoldiq) >= 100) {
                    count++;
                }
                startPos += value;
            }

            startPos = ((startPos % 100) + 100) % 100;
        }

        System.out.println("PART-2:" + count);
    }
}
