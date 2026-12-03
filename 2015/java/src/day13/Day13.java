package day13;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day13{
    private final String taskInput;
    private static final Pattern DIRECTION_REGEX = Pattern.compile("(\\w+) would (\\w+) (\\d+) happiness units by sitting next to (\\w+)");
    public Day13(String value){
        this.taskInput=value;
    }

    public void solution(){
        try{
            String  data   = new String(Files.readAllBytes(new File(taskInput).toPath())).trim();
            List<String> dataGr= List.of(data.split("\n"));
            Map<String, Integer> personsAttributes=getPersonAttributes(dataGr);
            Set<String> attendees = getAttendees(dataGr);
            List<List<String>> permutations = permute(new ArrayList<>(attendees));
            int partOneSum=calculateTotalHappiness(permutations, personsAttributes);
            System.out.println("Part 1: "+partOneSum);

            // 2-qism: o'zimizni ham qo'shamiz, hamma bilan baxt 0
            List<String> withMe = new ArrayList<>(attendees);
            withMe.add("Me");
            int partTwoSum=calculateTotalHappiness(permute(withMe), personsAttributes);
            System.out.println("Part 2: "+partTwoSum);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static int calculateTotalHappiness(List<List<String>> permutations, Map<String, Integer> personAttributes) {
        int maxHappiness = Integer.MIN_VALUE;

        for (List<String> permutation : permutations) {
            int totalHappiness = 0;

            for (int i = 0; i < permutation.size(); i++) {
                String person = permutation.get(i);
                String leftOne = permutation.get((i - 1 + permutation.size()) % permutation.size());
                String rightOne = permutation.get((i + 1) % permutation.size());

                totalHappiness += personAttributes.getOrDefault(person + " -> " + leftOne, 0);
                totalHappiness += personAttributes.getOrDefault(person + " -> " + rightOne, 0);
            }

            maxHappiness = Math.max(maxHappiness, totalHappiness);
        }

        return maxHappiness;
    }
     static List<List<String>> permute(List<String> input) {
        List<List<String>> result = new ArrayList<>();
        generatePermutations(input, 0, result);
        return result;
    }

     static void generatePermutations(List<String> arr, int index, List<List<String>> result) {
        if (index == arr.size() - 1) {
            result.add(new ArrayList<>(arr));
            return;
        }

        for (int i = index; i < arr.size(); i++) {
            Collections.swap(arr, i, index);
            generatePermutations(arr, index + 1, result);
            Collections.swap(arr, i, index); // Backtrack
        }
    }
    static  Set<String> getAttendees(List<String> data){
        Set<String> attendees = new HashSet<>();
        for (String person : data) {
            Matcher matcher = DIRECTION_REGEX.matcher(person);
            if (matcher.find()) {
                attendees.add(matcher.group(1));
            }
        }

        return attendees;
    }

    static Map<String,Integer> getPersonAttributes(List<String> data){
        Map<String,Integer> personAttr=new HashMap<>();
        for (String item:data){
            Matcher parsed = DIRECTION_REGEX.matcher(item);
            if(parsed.find()){
                String name = parsed.group(1);
                boolean isLose= Objects.equals(parsed.group(2), "lose");
                int count=Integer.parseInt( parsed.group(3));
                String neighbour=parsed.group(4);

                personAttr.put(name + " -> " + neighbour,isLose?-1*count:count);

            }
        }


        return  personAttr;
    }


}