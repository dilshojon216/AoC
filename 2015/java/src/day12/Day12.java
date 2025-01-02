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



        }  catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}