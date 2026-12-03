package day12;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day12 {
    private final String taskInput;

    public Day12(String input){
        this.taskInput=input;
    }

    public void solution(){
        try{
            String  data   = new String(Files.readAllBytes(new File(taskInput).toPath())).trim();
            Pattern pattern = Pattern.compile("-?\\d+");
            Matcher matcher = pattern.matcher(data);
            int partOneSum=0;
           while (matcher.find()){
               partOneSum+=Integer.parseInt(matcher.group());
           }
            System.out.println("Part 1: "+ partOneSum);

            // 2-qism: "red" qiymatli obyektlarni (va ularning ichini) hisobga olmaymiz
            pos = 0;
            System.out.println("Part 2: "+ sumWithoutRed(data));



        }  catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // ---- Oddiy rekursiv JSON o'quvchi ----
    private int pos;

    private long sumWithoutRed(String json) {
        return readValue(json);
    }

    private long readValue(String s) {
        char c = s.charAt(pos);
        if (c == '{') return readObject(s);
        if (c == '[') return readArray(s);
        if (c == '"') { readString(s); return 0; }
        int start = pos;
        if (c == '-') pos++;
        while (pos < s.length() && Character.isDigit(s.charAt(pos))) pos++;
        return Long.parseLong(s.substring(start, pos));
    }

    private String readString(String s) {
        int start = ++pos;
        while (s.charAt(pos) != '"') pos++;
        return s.substring(start, pos++);
    }

    private long readArray(String s) {
        pos++; // [
        long sum = 0;
        while (s.charAt(pos) != ']') {
            sum += readValue(s);
            if (s.charAt(pos) == ',') pos++;
        }
        pos++; // ]
        return sum;
    }

    private long readObject(String s) {
        pos++; // {
        long sum = 0;
        boolean red = false;
        while (s.charAt(pos) != '}') {
            readString(s);   // kalit
            pos++;           // :
            if (s.charAt(pos) == '"') {
                if (readString(s).equals("red")) red = true;
            } else {
                sum += readValue(s);
            }
            if (s.charAt(pos) == ',') pos++;
        }
        pos++; // }
        return red ? 0 : sum;
    }
}
