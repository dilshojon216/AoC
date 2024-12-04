package day2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static java.lang.Integer.parseInt;

public class Day2 {
    private static String taskInput;

    public Day2(String input) {
        taskInput = input;
    }

    public void solution() {
        try {


            BufferedReader br = new BufferedReader(new FileReader(taskInput));
            String line;
            int sumPart1 = 0;
            int sumPart2 = 0;
            while ((line = br.readLine()) != null) {
                ArrayList<String> numbers = new ArrayList<>(List.of(line.split(" ")));
                boolean good = isGood(numbers);
                if (good) {
                    sumPart1++;

                }
                boolean good2 = false;
                for (int i = 0; i < numbers.size(); i++) {
                    ArrayList<String> numbersClone = (ArrayList<String>) numbers.clone();
                    numbersClone.remove(i);
                    good2 = isGood(numbersClone);
                    if (good2) {
                        break;
                    }
                }
                if (good2) {
                    sumPart2++;
                }
            }


            System.out.println("Part1: " + sumPart1);
            System.out.println("Part2: " + sumPart2);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    static private boolean isSortedIncreasingOrDecreasing(ArrayList<String> list, boolean reverse) {
        for (int i = 0; i < list.size() - 1; i++) {
            if (!reverse) {
                if (parseInt(list.get(i)) > parseInt(list.get(i + 1))) {
                    return false;
                }
            } else {
                if (parseInt(list.get(i)) < parseInt(list.get(i + 1))) {
                    return false;
                }
            }
        }
        return true;
    }

    static private boolean isGood(ArrayList<String> list) {
        boolean incOrDec = isSortedIncreasingOrDecreasing(list, false) || isSortedIncreasingOrDecreasing(list, true);
        boolean good = true;
        for (int i = 0; i < list.size() - 1; i++) {

            int difference = Math.abs(parseInt(list.get(i)) - parseInt(list.get(i + 1)));

            if (!(difference >= 1 && difference <= 3)) {
                good = false;
            }
        }
        return incOrDec && good;
    }

}
