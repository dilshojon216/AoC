package  day6;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public  class Day6{
    private final String taskInput;
    public Day6(String input){
        this.taskInput=input;
    }


    public void  solution(){

        try {
            String  data  = new String(Files.readAllBytes(new File(taskInput).toPath())).trim();
            List<String> dataGr= List.of(data.split("\n"));
            byte[] lightsPart1 = new byte[1000 * 1000];
            byte[] lightsPart2 = new byte[1000 * 1000];

            dataGr.forEach(string -> {
                CoordinateCommand commandData=parseCommandPart1(string);
                for (int x = commandData.x1; x <= commandData.x2; x++) {
                    for (int y=commandData.y1; y<=commandData.y2;y++){
                        int index= 1000*x+y;
                        if(Objects.equals(commandData.command, "turn on")) lightsPart1[index]=1;
                        if(Objects.equals(commandData.command, "turn off")) lightsPart1[index]=0;
                        if(Objects.equals(commandData.command, "toggle")) lightsPart1[index]= (byte) (lightsPart1[index]==0?1:0);
                    }

                }
            });

            long sumPart1= 0;
            for (byte light : lightsPart1){
                if(light==1){
                    sumPart1++;
                }
            }

            System.out.println("Part 1 : " + sumPart1);



            dataGr.forEach(string -> {
                CoordinateCommand commandData=parseCommandPart1(string);
                for (int x = commandData.x1; x <= commandData.x2; x++) {
                    for (int y=commandData.y1; y<=commandData.y2;y++){
                        int index= 1000*x+y;
                        switch (commandData.command){
                            case  "turn on":  lightsPart2[index]+=1;break;
                            case  "turn off": lightsPart2[index]= (byte) (lightsPart2[index]==0?0:lightsPart2[index] - 1);break;
                            case  "toggle": lightsPart2[index]+=2;break;

                        }

                    }

                }
            });

            long sumPart2= 0;
            for (byte light : lightsPart2){
                sumPart2+=light;
            }

            System.out.println("Part 2 : " + sumPart2);




        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    CoordinateCommand parseCommandPart1(String data){
        CoordinateCommand currentPosition = new CoordinateCommand(0,0,0,0,"");
        String regex = "(turn on|turn off|toggle) (\\d+),(\\d+) through (\\d+),(\\d+)";
        Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(data);
            if (matcher.matches()) {
                currentPosition.command=matcher.group(1);
                currentPosition.x1= Integer.parseInt(matcher.group(2));
                currentPosition.y1 = Integer.parseInt(matcher.group(3));
                currentPosition.x2= Integer.parseInt(matcher.group(4));
                currentPosition.y2 = Integer.parseInt(matcher.group(5));


            }



        return  currentPosition;
    }

}


class CoordinateCommand{
    String command;
    int x1;
    int x2;
    int y1;
    int y2;

    public  CoordinateCommand(int x1, int x2, int y1, int y2, String command){
        this.command=command;
        this.x1=x1;
        this.x2=x2;
        this.y1=y1;
        this.y2=y2;
    }
}