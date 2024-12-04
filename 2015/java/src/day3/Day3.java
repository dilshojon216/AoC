package day3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Objects;

public  class Day3 {
    private final String taskInput;
    public Day3(String input){
        this.taskInput=input;
    }
    public void solution(){
        try {
//            BufferedReader br = new BufferedReader(new FileReader(taskInput));
//            String line= br.readLine();
//            solution1(line);

            System.out.println(  calcSing(5,10));

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    float calcSing(float x, int n){
        float sum=0;
        for (int i = 0; i <= n; i++) {
            double upSum=Math.pow(x,2*i+1);
            double downSum=1;
            for (int j=1;j<=((2*i)+1);j++){
                downSum*=(2*j+1);
            }
            sum+= (float) ((Math.pow(-1,i)*upSum)/downSum);
        }
        return sum;
    }



    static void solution1(String string){
        int countHouse=1;

        String[] delivers=string.split("");
        String lastDeliver=delivers[0];
        for (String deliver : delivers) {
            if (Objects.equals(deliver, "^") && !Objects.equals(lastDeliver, "v") )
                countHouse++;
//            if(Objects.equals(deliver, "^") &&  Objects.equals(lastDeliver, "v"))countHouse--;
            if (Objects.equals(deliver, "v") && !Objects.equals(lastDeliver, "^"))
                countHouse++;
//            if(Objects.equals(deliver, "v") &&  Objects.equals(lastDeliver, "^"))countHouse--;

            if (Objects.equals(deliver, ">") && !Objects.equals(lastDeliver, "<") )
                countHouse++;
//            if(Objects.equals(deliver, ">") && Objects.equals(lastDeliver, "<"))countHouse--;
            if (Objects.equals(deliver, "<") && !Objects.equals(lastDeliver, ">") )
                countHouse++;
//            if(Objects.equals(deliver, "<") &&  Objects.equals(lastDeliver, ">"))countHouse--;
            lastDeliver = deliver;
        }

        System.out.println("Task1 answer:"+countHouse);
    }
}