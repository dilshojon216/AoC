package day1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Time;
import java.util.Objects;
import java.util.Timer;

public class Day1{
    private static String taskInput;
    public Day1(String input){
        taskInput=input;
    }

    public void solution(){

       try {
           BufferedReader br = new BufferedReader(new FileReader(taskInput));
           String line= br.readLine();
           solution1(line);
           solution2(line);
       } catch (Exception e) {
           throw new RuntimeException(e);
       }

    }

    static   void  solution1(String line){
      try {
          int countBracket=0;
          String[] brackets=line.split("");
          for (String bracket : brackets) {
              if (Objects.equals(bracket, "(")) {
                  countBracket+=1;
              }else if(Objects.equals(bracket, ")")){
                  countBracket-=1;
              }
          }
          System.out.println("Task1 answer:"+countBracket);
      } catch (Exception e) {
          throw new RuntimeException(e);
      }
    }
    static   void  solution2(String line){
       try {

           int countBracket=0;
           int countFloor=0;
           String[] brackets=line.split("");
           for (String bracket : brackets) {
                   if(countBracket==-1){
                       break;
                   }
               if (Objects.equals(bracket, "(")) {
                   countBracket+=1;
               }else if(Objects.equals(bracket, ")")){
                   countBracket-=1;
               }
               countFloor++;
           }
           System.out.println("Task-2 answer:"+countFloor);
       } catch (Exception e) {
           throw new RuntimeException(e);
       }
    }
}