package day2;

import java.io.BufferedReader;
import java.io.FileReader;

public class Day2{
    private final String taskInput;
    public Day2(String input){
        this.taskInput=input;
    }
    public void solution(){
        try {
            BufferedReader br = new BufferedReader(new FileReader(taskInput));
            solution1(br);
            BufferedReader br2 = new BufferedReader(new FileReader(taskInput));
            solution2(br2);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    static  void  solution1(BufferedReader br){
       try {
           String line;
           int sumSquare=0;
           while ((line = br.readLine()) != null){

              String[] parameters=line.split("x");
              int l=Integer.parseInt(parameters[0]);
              int w=Integer.parseInt(parameters[1]);
              int h=Integer.parseInt(parameters[2]);
              int totalSquare=(2*l*w+2*w*h+2*h*l);
              int minSquare=Math.min(l*w,Math.min(w*h,h*l));
              totalSquare+=minSquare;
              sumSquare+=totalSquare;

           }
           System.out.println("Task1 answer:"+sumSquare);
       } catch (Exception e) {
           throw new RuntimeException(e);
       }
    }
    static   void  solution2(BufferedReader br){
        try {
            String line;
            int sumSquare=0;
            while ((line = br.readLine()) != null){
                String[] parameters=line.split("x");
                int l=Integer.parseInt(parameters[0]);
                int w=Integer.parseInt(parameters[1]);
                int h=Integer.parseInt(parameters[2]);
                // Lenta: eng kichik tomonning perimetri (2 * ikki kichik o'lcham) + bant uchun hajm
                int smallestPerimeter=2*(l+w+h-Math.max(l,Math.max(w,h)));
                int totalSquare=smallestPerimeter+l*w*h;
                sumSquare+=totalSquare;

            }
            System.out.println("Task2 answer:"+sumSquare);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}