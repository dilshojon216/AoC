package day13;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class Day13{
    private final String taskInput;

    public Day13(String value){
        this.taskInput=value;
    }

    public void solution(){
        try{
            String  data   = new String(Files.readAllBytes(new File(taskInput).toPath())).trim();
            List<String> dataGr= List.of(data.split("\n"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}