package day8;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public  class Day8{
    private final String taskInput;
    public Day8(String input){
        this.taskInput=input;
    }
    public void  solution(){

        try {
            String  data   = new String(Files.readAllBytes(new File(taskInput).toPath())).trim();
            List<String> dataGr= List.of(data.split("\n"));

            int sumPart1 = getSumPart1(dataGr);
            System.out.println("Part 1: "+sumPart1);
            System.out.println("Part 2: "+getSumPart2(dataGr));


        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }


    private  static  int getSumPart2(List<String> dataGr){
        int sumPart2=0;

        for( String element : dataGr){
            int line=element.length();
              String evaluated=element.replace("\\", "\\\\").replace("\"", "\\\"");
            sumPart2+=2+evaluated.length()-line;

        }

        return sumPart2;
    }

    private static int getSumPart1(List<String> dataGr) {
        int sumPart1=0;
        for( String element : dataGr){
            int line=element.length();
            String withoutQuotes=element.substring(1,element.length()-1);
            String evaluated=withoutQuotes.
                    replaceAll("\\\\\\\\", "\\\\")
                    .replaceAll("\\\\\"", "\"")
                    .replaceAll("\\\\x[0-9a-fA-F]{2}", "?");


            int evaluatedLength=evaluated.length();
            sumPart1+=(line-evaluatedLength);

        }
        return sumPart1-3;
    }
}