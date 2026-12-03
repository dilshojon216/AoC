package day12;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class Day12 {
    private final String taskInput;

    public Day12(String input) {
        taskInput = input;
    }

    public void solution() {
        try (BufferedReader br = new BufferedReader(new FileReader(taskInput))) {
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
        long result = 0;
        // TODO: Part 1
        System.out.println("PART-1:" + result);
    }

    static void solution2(ArrayList<String> data) {
        long result = 0;
        // TODO: Part 2
        System.out.println("PART-2:" + result);
    }
}
