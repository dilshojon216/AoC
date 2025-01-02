package  day7;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public  class Day7{
    private  final String taskInput;
    private static final Pattern COMMAND_REGEX = Pattern.compile("[A-Z]+");
    private static final Pattern ARGUMENTS_REGEX = Pattern.compile("[a-z0-9]+");
    private static final Map<String, Instruction> instructions = new HashMap<>();
    private static final Map<String, Integer> wires = new HashMap<>();
    public  Day7(String input){
        this.taskInput=input;
    }
    public void  solution(){
        try {

            String  data  = new String(Files.readAllBytes(new File(taskInput).toPath())).trim();
            List<String> dataGr= List.of(data.split("\n"));
            for (String element: dataGr){
                Instruction instruction=parseInstruction(element);
                instructions.put(instruction.destination,instruction);
            }
            int sumPart1=calculateWire("a");
            System.out.println("Part 1: "+ sumPart1);

            wires.clear();
            instructions.put("b",new Instruction(null,List.of(sumPart1), "b"));
            System.out.println("Part 2: "+ calculateWire("a"));

        } catch (IOException e) {

            throw new RuntimeException(e);
        }

    }
    private static int calculateWire(String wireName) {

        if (wires.containsKey(wireName)) {
            return wires.get(wireName);
        }

        Instruction instruction = instructions.get(wireName);
        if (instruction == null) {
            return Integer.parseInt(wireName);
        }

        int result;
        if (instruction.command == null) {

            result = calculateWire( instruction.args.getFirst().toString());
        } else {
            result = switch (instruction.command) {
                case "AND" -> calculateWireArg(instruction.args.get(0)) &
                        calculateWireArg(instruction.args.get(1)) & 0xFFFF;
                case "OR" -> calculateWireArg(instruction.args.get(0)) |
                        calculateWireArg(instruction.args.get(1)) & 0xFFFF;
                case "LSHIFT" -> calculateWireArg(instruction.args.get(0)) <<
                        calculateWireArg(instruction.args.get(1)) & 0xFFFF;
                case "RSHIFT" -> calculateWireArg(instruction.args.get(0)) >>
                        calculateWireArg(instruction.args.get(1)) & 0xFFFF;
                case "NOT" -> ~calculateWireArg(instruction.args.get(0)) & 0xFFFF;
                default -> throw new IllegalArgumentException("Unknown command: " + instruction.command);
            };
        }

        wires.put(wireName, result);
        return result;
    }

    private static int calculateWireArg(Object arg) {
        if (arg instanceof Integer) {
            return (int) arg;
        }
        return calculateWire((String) arg);
    }


    private static Instruction parseInstruction(String instruction){
        Matcher commandMatcher = COMMAND_REGEX.matcher(instruction);
        Matcher argumentsMatcher = ARGUMENTS_REGEX.matcher(instruction);

        List<String> args = new ArrayList<>();
        while (argumentsMatcher.find()) {
            args.add(argumentsMatcher.group());
        }

        String command = commandMatcher.find() ? commandMatcher.group() : null;
        String destination = args.removeLast();

        List<Object> parsedArgs = new ArrayList<>();
        for (String arg : args) {
            parsedArgs.add(isNumeric(arg) ? Integer.parseInt(arg) : arg);
        }

        return new Instruction(command, parsedArgs, destination);
    }


    private static boolean isNumeric(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private static class Instruction {
        String command;
        List<Object> args;
        String destination;

        Instruction(String command, List<Object> args, String destination) {
            this.command = command;
            this.args = args;
            this.destination = destination;
        }

        @Override
        public String toString() {
            return "{"+this.command+" "+ this.args+" "+ this.destination+"}";
        }
    }
}

