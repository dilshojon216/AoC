package day19;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

public class Day19 {
    private final String taskInput;

    record Rule(String from, String to) {}
    record Pair(String left, String right) {}
    record Head(String symbol, int cost) {}

    private static final Pattern ATOM = Pattern.compile("[A-Z][a-z]?|e");

    public Day19(String input) {
        this.taskInput = input;
    }

    public void solution() {
        try {
            String data = new String(Files.readAllBytes(new File(taskInput).toPath())).trim();
            System.out.println("Part 1: " + part1(data));
            System.out.println("Part 2: " + part2(data));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static List<Rule> parseRules(String data) {
        List<Rule> rules = new ArrayList<>();
        for (String line : data.split("\n")) {
            String[] parts = line.trim().split(" => ");
            if (parts.length == 2) rules.add(new Rule(parts[0], parts[1]));
        }
        return rules;
    }

    // Molekula: qoidalardan keyingi oxirgi qator
    static String parseMolecule(String data) {
        String[] lines = data.trim().split("\n");
        return lines[lines.length - 1].trim();
    }

    // Bitta almashtirish bilan hosil bo'ladigan barcha HAR XIL molekulalar
    static Set<String> replaceOnce(List<Rule> rules, String molecule) {
        Set<String> result = new HashSet<>();
        for (Rule r : rules) {
            // from ning har bir uchrashi (ustma-ust tushsa ham) alohida variant
            for (int i = molecule.indexOf(r.from()); i >= 0; i = molecule.indexOf(r.from(), i + 1)) {
                result.add(molecule.substring(0, i) + r.to() + molecule.substring(i + r.from().length()));
            }
        }
        return result;
    }

    static int part1(String data) {
        return replaceOnce(parseRules(data), parseMolecule(data)).size();
    }

    static List<String> atoms(String molecule) {
        return ATOM.matcher(molecule).results().map(m -> m.group()).toList();
    }

    static boolean relax(Map<String, Integer> cell, String symbol, int cost) {
        Integer old = cell.get(symbol);
        if (old != null && old <= cost) return false;
        cell.put(symbol, cost);
        return true;
    }

    // CYK: table[i][n] = i dan boshlangan n ta atomni qaysi belgidan, necha qadamda yasash mumkin
    static int part2(String data) {
        Map<Pair, List<Head>> binary = new HashMap<>(); // A -> B C
        Map<String, List<String>> unit = new HashMap<>(); // A -> B (1 qadam)
        for (Rule r : parseRules(data)) {
            List<String> parts = atoms(r.to());
            if (parts.size() == 1) {
                unit.computeIfAbsent(parts.get(0), k -> new ArrayList<>()).add(r.from());
                continue;
            }
            String head = r.from();
            int cost = 1;
            // Uzun o'ng tomon zanjirga bo'linadi; narx faqat birinchi bo'g'inda
            while (parts.size() > 2) {
                String rest = String.join("+", parts.subList(1, parts.size()));
                binary.computeIfAbsent(new Pair(parts.get(0), rest), k -> new ArrayList<>()).add(new Head(head, cost));
                head = rest;
                cost = 0;
                parts = parts.subList(1, parts.size());
            }
            binary.computeIfAbsent(new Pair(parts.get(0), parts.get(1)), k -> new ArrayList<>()).add(new Head(head, cost));
        }

        List<String> tokens = atoms(parseMolecule(data));
        int size = tokens.size();
        List<List<Map<String, Integer>>> table = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            List<Map<String, Integer>> row = new ArrayList<>();
            for (int n = 0; n <= size; n++) row.add(new HashMap<>());
            table.add(row);
        }
        for (int n = 1; n <= size; n++) {
            for (int i = 0; i + n <= size; i++) {
                Map<String, Integer> cell = table.get(i).get(n);
                if (n == 1) cell.put(tokens.get(i), 0);
                for (int k = 1; k < n; k++) {
                    Map<String, Integer> left = table.get(i).get(k), right = table.get(i + k).get(n - k);
                    if (left.isEmpty() || right.isEmpty()) continue;
                    for (var b : left.entrySet())
                        for (var c : right.entrySet())
                            for (Head h : binary.getOrDefault(new Pair(b.getKey(), c.getKey()), List.of()))
                                relax(cell, h.symbol(), b.getValue() + c.getValue() + h.cost());
                }
                ArrayDeque<String> todo = new ArrayDeque<>(cell.keySet());
                while (!todo.isEmpty()) {
                    String b = todo.pop();
                    for (String a : unit.getOrDefault(b, List.of()))
                        if (relax(cell, a, cell.get(b) + 1)) todo.push(a);
                }
            }
        }
        return table.get(0).get(size).getOrDefault("e", -1);
    }
}
