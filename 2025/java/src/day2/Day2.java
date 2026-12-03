package day2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

import static java.lang.Integer.parseInt;

public class Day2 {

    private static String taskInput;

    public Day2(String input) {
        taskInput = input;


    }

    public void solution() {

        try {
            BufferedReader br = new BufferedReader(new FileReader(taskInput));
            String line = br.readLine();
            String[] dataList = line.split(",");
            long sumData = 0;
            long sumData2 = 0;
            for (String valueString : dataList) {
                System.out.println(valueString);
                String[] k = valueString.split("-");
                long startValue = Long.parseLong(k[0]);
                long endValue = Long.parseLong(k[1]);
                System.out.println("value1" + startValue + "-" + "value2" + endValue);
                for (long i = startValue; i <= endValue; i++) {
                    if (isInvalidIDPart1(i)) {
                        sumData += i;
                    }
                    if (isInvalidID2(i)) {
                        sumData2 += i;
                    }
                }

            }

            System.out.println("Natija1:" + sumData);
            System.out.println("Natija2:" + sumData2);


        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }


    private static boolean isInvalidIDPart1(long n) {
        String s = String.valueOf(n);

        if (s.length() % 2 != 0)
            return false;

        int half = s.length() / 2;
        String a = s.substring(0, half);
        String b = s.substring(half);

        return a.equals(b);
    }

    private static boolean isInvalidID2(long id) {
        String s = String.valueOf(id);
        int l = s.length();


        for (int len = 1; len <= l / 2; len++) {
            if (l % len != 0) continue;

            int repeat = l / len; //

            if (repeat < 2) continue;

            String pattern = s.substring(0, len);

            boolean ok = true;
            for (int i = 1; i < repeat; i++) {
                if (!s.substring(i * len, (i + 1) * len).equals(pattern)) {
                    ok = false;
                    break;
                }
            }

            if (ok) return true;
        }

        return false;
    }


}
