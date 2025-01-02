package day6;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public  class Day6 {
    private static String taskInput;
    public Day6(String input){
        taskInput=input;
    }

    public void solution(){
        try{
            String data = new String(Files.readAllBytes(new File(taskInput).toPath())).trim();
             String[] dataGr=data.split("\n");
            System.out.println(Arrays.toString(dataGr));

             int sumPart1=0;
             int sumPart2=0;

             int startColumn=-1;
             int startRow=-1;
             int rowLength=dataGr.length;
             int columLength=dataGr[0].length();


            for (int i = 0; i < rowLength; i++) {
                for (int j = 0; j < columLength; j++) {
                    if(dataGr[i].charAt(j)=='^'){
                        startColumn=j;
                        startRow=i;
                    }

                }
            }

            for (int i = 0; i <rowLength ; i++) {
                for(int j=0;j<columLength;j++){
                     int rowIndex=startRow;
                     int columIndex=startColumn;
                     int direction=0; // 0-up 1-right 2-down 3-left
                    Set<String> seen = new HashSet<>();
                    Set<String> seenRC = new HashSet<>();
                    while (true){
                        String state=rowIndex+","+columIndex+","+direction;
                        seen.add(state);
                        seenRC.add(rowIndex+","+ columIndex);
                        // Direction offsets
                        int[][] directions = { {-1, 0}, {0, 1}, {1, 0}, {0, -1} };
                        int dr = directions[direction][0];
                        int dc = directions[direction][1];
                        int rr = rowIndex + dr;
                        int cc = columIndex + dc;
                        // Check grid boundaries
                        if (!(0 <= rr && rr < rowLength && 0 <= cc && cc < columLength)) {
                            if (dataGr[i].charAt(j) == '#') {
                                sumPart1 = seenRC.size();
                            }
                            break;
                        }
                        // Check for obstacles or target position

                        if (dataGr[rr].charAt(cc) == '#' || (rr == i && cc == j)) {

                            direction = (direction + 1) % 4; // Turn clockwise

                        } else {
                            rowIndex = rr;
                            columIndex = cc; // Move forward
                        }
                    }
                }
            }

            System.out.println("Part1: " + sumPart1);

            System.out.println("Part2: " + sumPart2);


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}