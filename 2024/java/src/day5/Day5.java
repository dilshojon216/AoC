package day5;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

public class Day5 {
    private static String taskInput;
    public Day5(String input){
        taskInput=input;
    }

    public void solution(){
        try {


            String data = new String(Files.readAllBytes(new File(taskInput).toPath())).trim();

            String[] sections = data.split("\n\n");
            String[] edges = sections[0].split("\n");
            String[] queries = sections[1].split("\n");
            Map<Integer, Set<Integer>> pageNumberLeft = new HashMap<>();
            Map<Integer, Set<Integer>> pageNumberRight = new HashMap<>();


            for (String edge : edges) {
                String[] parts = edge.split("\\|");
                int x = Integer.parseInt(parts[0]);
                int y = Integer.parseInt(parts[1]);

                pageNumberLeft.computeIfAbsent(y, k -> new HashSet<>()).add(x);
                pageNumberRight.computeIfAbsent(x, k -> new HashSet<>()).add(y);
            }

            int sumPart1 = 0;
            int sumPart2 = 0;

            for (String query : queries) {
                List<Integer> vs = Arrays.stream(query.split(","))
                        .map(Integer::parseInt)
                        .toList();
                if (vs.size() % 2 != 1) {
                    continue;
                }

                boolean ok = true;

                for (int i = 0; i < vs.size(); i++) {
                    int x = vs.get(i);
                    for (int j = i + 1; j < vs.size(); j++) {
                        int y = vs.get(j);
                        if (pageNumberLeft.getOrDefault(x, Collections.emptySet()).contains(y)) {
                            ok = false;
                            break;
                        }
                    }
                    if (!ok) break;
                }

                if (ok) {

                    sumPart1 += vs.get(vs.size() / 2);
                } else {
                    List<Integer> good = new ArrayList<>();
                    Deque<Integer> queue = new ArrayDeque<>();
                    Map<Integer, Integer> dT = new HashMap<>();


                    for (int v : vs) {
                        dT.put(v, (int) pageNumberLeft.getOrDefault(v, Collections.emptySet())
                                .stream()
                                .filter(vs::contains)
                                .count());
                    }
                    for (int v : vs) {
                        if (dT.get(v) == 0) {
                            queue.add(v);
                        }
                    }


                    while (!queue.isEmpty()) {
                        int x = queue.poll();
                        good.add(x);
                        for (int y : pageNumberRight.getOrDefault(x, Collections.emptySet())) {
                            if (dT.containsKey(y)) {
                                dT.put(y, dT.get(y) - 1);
                                if (dT.get(y) == 0) {
                                    queue.add(y);
                                }
                            }
                        }
                    }
                    sumPart2 += good.get(good.size() / 2);
                }
            }






            System.out.println("Part1: " + sumPart1);

            System.out.println("Part2: " + sumPart2);

        } catch (IOException e) {

            throw new RuntimeException(e);
        }
    }
}
