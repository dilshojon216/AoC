package day3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

public  class Day3 {
    private final String taskInput;
    public Day3(String input){
        this.taskInput=input;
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

    static void solution1(String string){
        HashSet<String> coordinates = new HashSet<String>();
        coordinates.add("0x0");
        Coordinate curCoords = new Coordinate(0, 0);
        for (char direction : string.toCharArray()){
            Coordinate newCoordinates = new Coordinate(curCoords.x, curCoords.y);
            switch (direction){
                case '^': newCoordinates.y+=1;break;
                case 'v': newCoordinates.y-=1;break;
                case '>': newCoordinates.x+=1;break;
                case '<': newCoordinates.x-=1;break;
                default: throw new IllegalArgumentException("Invalid direction: " + direction);
            }
            coordinates.add(newCoordinates.x + "x" + newCoordinates.y);
            curCoords = newCoordinates;
        }

        System.out.println("Part 1: " +coordinates.size());

    }
    static  void solution2(String string){
        StringBuilder santaDirections=new StringBuilder();
        StringBuilder robotSantaDirections=new StringBuilder();

        for (int i=0;i<string.length();i++){
            if(i%2==0){
                santaDirections.append(string.charAt(i));
            }else {
                robotSantaDirections.append(string.charAt(i));
            }
        }

        HashSet<Object> visitedCoordinates = new HashSet<>();

        visitedCoordinates.addAll(traverse(santaDirections.toString()));
        visitedCoordinates.addAll(traverse(robotSantaDirections.toString()));
        System.out.println("Part 2: " +visitedCoordinates.size());

    }

    static List<String> traverse(String directions) {  // List to store visited coordinates, starting with "0x0"

        List<String> visitedCoordinates = new ArrayList<>();
        visitedCoordinates.add("0x0");

        // Current position of the traveler
        Coordinate currentPosition = new Coordinate(0, 0);

        // Iterate through the directions
        for (char direction : directions.toCharArray()) {
            // Update the position based on the direction
            if (direction == '^') currentPosition.y++;
            if (direction == 'v') currentPosition.y--;
            if (direction == '>') currentPosition.x++;
            if (direction == '<') currentPosition.x--;

            // Add the new coordinate to the visited list
            visitedCoordinates.add(currentPosition.x + "x" + currentPosition.y);
        }

        return visitedCoordinates;
    }
}

 class Coordinate {
    int x;
    int y;

    public Coordinate(int x, int y) {
        this.x = x;
        this.y = y;
    }
}