package day9;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public  class Day9{
    private  final String taskInput;
    private static final   Pattern DIRECTION_REGEX = Pattern.compile("(\\w+) to (\\w+) = (\\d+)");

    public Day9(String input){
        this.taskInput=input;
    }

    public  void solution(){
         try {
             String  data   = new String(Files.readAllBytes(new File(taskInput).toPath())).trim();
             List<String> dataGr= List.of(data.split("\n"));

             Map<String,Integer> allDistance=buildDistanceMap(dataGr);

             List<String> places=new ArrayList<>(buildPlaceMap(dataGr));
             ArrayList<ArrayList<String>> allRoutes=buildAllRoutes(places);
             List<Integer> allPossibleDistances = calculateDistances(allRoutes, allDistance);
             int sumPart1 = allPossibleDistances.stream().min(Integer::compareTo).orElseThrow();
             int sumPart2 = allPossibleDistances.stream().max(Integer::compareTo).orElseThrow();


             System.out.println("Part 1: "+sumPart1);
             System.out.println("Part 2: "+sumPart2);



         } catch (IOException e) {
             throw new RuntimeException(e);
         }
    }

     List<Integer> calculateDistances(ArrayList<ArrayList<String>> routes, Map<String, Integer> distances) {
        List<Integer> allDistances = new ArrayList<>();
        for (List<String> route : routes) {
            int total = 0;
            for (int i = 0; i < route.size() - 1; i++) {
                String key = route.get(i) + "->" + route.get(i + 1);

                total += distances.getOrDefault(key, 0);
            }
            allDistances.add(total);
        }
        return allDistances;
    }

    ArrayList<ArrayList<String>> buildAllRoutes(List<String> places){
        ArrayList<ArrayList<String>> result = new ArrayList<>();
        if (places.isEmpty()) {
            result.add(new ArrayList<>());
            return result;
        }

        for (int i = 0; i < places.size(); i++) {
            String current = places.get(i);
            List<String> remaining = new ArrayList<>(places);
            remaining.remove(i);

            for (List<String> subPerm : buildAllRoutes(remaining)) {
                ArrayList<String> newPerm = new ArrayList<>();
                newPerm.add(current);
                newPerm.addAll(subPerm);
                result.add(newPerm);
            }
        }
        return result;
    }

    private  static    Map<String,Integer> buildDistanceMap(List<String> data){
        Map<String,Integer> maps=new HashMap<>();
        for(String dataCity:data) {
            Matcher parsed = DIRECTION_REGEX.matcher(dataCity);
            if (parsed.matches()) {
                String cityNameLeft = parsed.group(1) + "->" + parsed.group(2);
                String cityNameRight=parsed.group(2)+"->"+parsed.group(1);
                int distance = Integer.parseInt(parsed.group(3));
                maps.put(cityNameLeft, distance);
                maps.put(cityNameRight,distance);
            }
        }

        return  maps;
    }
    private  static  Set<String> buildPlaceMap(List<String> data){
        Set<String> places=new HashSet<>();
        for(String dataCity:data) {
            Matcher parsed = DIRECTION_REGEX.matcher(dataCity);
            if (parsed.matches()) {
                places.add(parsed.group(1));
                places.add(parsed.group(2));
            }
        }
        return places;
    }
}