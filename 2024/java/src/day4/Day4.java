package day4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.regex.Matcher;

public class Day4 {

    private static String taskInput;

    public Day4(String input) {
        taskInput = input;
    }

    public void solution() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(taskInput));
            String line;
            int sumPart1=0;
            int sumPart2=0;
            ArrayList<ArrayList<String>> arrayLists=new ArrayList<>();
            while ((line = br.readLine()) != null){
                ArrayList<String> arrayList = new ArrayList<>(List.of(line.split("")));
                arrayLists.add(arrayList);
            }

            for (int i = 0; i <arrayLists.size() ; i++) {
                for (int j = 0; j <arrayLists.get(i).size() ; j++) {
                  if(j+3<arrayLists.get(i).size() && Objects.equals(arrayLists.get(i).get(j), "X") && Objects.equals(arrayLists.get(i).get(j+1),"M") &&  Objects.equals(arrayLists.get(i).get(j+2),"A") && Objects.equals(arrayLists.get(i).get(j+3),"S"))  sumPart1++;
                  if(i+3<arrayLists.size() && Objects.equals(arrayLists.get(i).get(j), "X") && Objects.equals(arrayLists.get(i+1).get(j),"M") &&  Objects.equals(arrayLists.get(i+2).get(j),"A") && Objects.equals(arrayLists.get(i+3).get(j),"S")) sumPart1++;
                  if((i+3<arrayLists.size() && j+3<arrayLists.get(i).size()) && Objects.equals(arrayLists.get(i).get(j), "X") && Objects.equals(arrayLists.get(i+1).get(j+1),"M") &&  Objects.equals(arrayLists.get(i+2).get(j+2),"A") && Objects.equals(arrayLists.get(i+3).get(j+3),"S")) sumPart1++;
                  if(j+3<arrayLists.get(i).size() && Objects.equals(arrayLists.get(i).get(j), "S") && Objects.equals(arrayLists.get(i).get(j+1),"A") &&  Objects.equals(arrayLists.get(i).get(j+2),"M") && Objects.equals(arrayLists.get(i).get(j+3),"X"))  sumPart1++;
                  if(i+3<arrayLists.size() && Objects.equals(arrayLists.get(i).get(j), "S") && Objects.equals(arrayLists.get(i+1).get(j),"A") &&  Objects.equals(arrayLists.get(i+2).get(j),"M") && Objects.equals(arrayLists.get(i+3).get(j),"X")) sumPart1++;
                  if((i+3<arrayLists.size() && j+3<arrayLists.get(i).size()) && Objects.equals(arrayLists.get(i).get(j), "S") && Objects.equals(arrayLists.get(i+1).get(j+1),"A") &&  Objects.equals(arrayLists.get(i+2).get(j+2),"M") && Objects.equals(arrayLists.get(i+3).get(j+3),"X")) sumPart1++;
                  if(i-3>=0 && j+3<arrayLists.get(i).size() && Objects.equals(arrayLists.get(i).get(j), "S") && Objects.equals(arrayLists.get(i-1).get(j+1),"A") &&  Objects.equals(arrayLists.get(i-2).get(j+2),"M") && Objects.equals(arrayLists.get(i-3).get(j+3),"X")) sumPart1++;
                  if(i-3>=0 && j+3<arrayLists.get(i).size() && Objects.equals(arrayLists.get(i).get(j), "X") && Objects.equals(arrayLists.get(i-1).get(j+1),"M") &&  Objects.equals(arrayLists.get(i-2).get(j+2),"A") && Objects.equals(arrayLists.get(i-3).get(j+3),"S")) sumPart1++;

//                    if r+2<R and c+2<C and G[r][c]=='M' and G[r+1][c+1]=='A' and G[r+2][c+2]=='S' and G[r+2][c]=='M' and G[r][c+2]=='S':
//                    p2 += 1
//                    if r+2<R and c+2<C and G[r][c]=='M' and G[r+1][c+1]=='A' and G[r+2][c+2]=='S' and G[r+2][c]=='S' and G[r][c+2]=='M':
//                    p2 += 1
//                    if r+2<R and c+2<C and G[r][c]=='S' and G[r+1][c+1]=='A' and G[r+2][c+2]=='M' and G[r+2][c]=='M' and G[r][c+2]=='S':
//                    p2 += 1
//                    if r+2<R and c+2<C and G[r][c]=='S' and G[r+1][c+1]=='A' and G[r+2][c+2]=='M' and G[r+2][c]=='S' and G[r][c+2]=='M':
//                    p2 += 1
//
                  if(i+2<arrayLists.size() && j+2<arrayLists.get(i).size() &&  Objects.equals(arrayLists.get(i).get(j), "M") &&
                          Objects.equals(arrayLists.get(i+1).get(j+1),"A") &&
                          Objects.equals(arrayLists.get(i+2).get(j+2),"S") &&
                          Objects.equals(arrayLists.get(i+2).get(j),"M") &&
                          Objects.equals(arrayLists.get(i).get(j+2),"S"))  sumPart2++;

                  if(i+2<arrayLists.size() && j+2<arrayLists.get(i).size() &&  Objects.equals(arrayLists.get(i).get(j), "M") &&
                            Objects.equals(arrayLists.get(i+1).get(j+1),"A") &&
                            Objects.equals(arrayLists.get(i+2).get(j+2),"S") &&
                            Objects.equals(arrayLists.get(i+2).get(j),"S") &&
                            Objects.equals(arrayLists.get(i).get(j+2),"M"))  sumPart2++;

                  if(i+2<arrayLists.size() && j+2<arrayLists.get(i).size() &&  Objects.equals(arrayLists.get(i).get(j), "S") &&
                            Objects.equals(arrayLists.get(i+1).get(j+1),"A") &&
                            Objects.equals(arrayLists.get(i+2).get(j+2),"M") &&
                            Objects.equals(arrayLists.get(i+2).get(j),"M") &&
                            Objects.equals(arrayLists.get(i).get(j+2),"S"))  sumPart2++;

                  if(i+2<arrayLists.size() && j+2<arrayLists.get(i).size() &&  Objects.equals(arrayLists.get(i).get(j), "S") &&
                            Objects.equals(arrayLists.get(i+1).get(j+1),"A") &&
                            Objects.equals(arrayLists.get(i+2).get(j+2),"M") &&
                            Objects.equals(arrayLists.get(i+2).get(j),"S") &&
                            Objects.equals(arrayLists.get(i).get(j+2),"M"))  sumPart2++;


                }

            }
            System.out.println("Part1: " + sumPart1);

            System.out.println("Part2: " + sumPart2);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
