package day10;


public  class Day10{
    private final String taskInput;
    public Day10(String input){
        this.taskInput=input;
    }
    public void solution(){

        String resultAnswerPartOne=taskInput;
        for (int i = 0; i < 40; i++) {
            resultAnswerPartOne=lookAndSay(resultAnswerPartOne);
        }
        System.out.println("Part 1: "+ resultAnswerPartOne.length());


        String resultAnswerPartTwo=resultAnswerPartOne;
        for (int i = 0; i < 10; i++) {
            resultAnswerPartTwo=lookAndSay(resultAnswerPartTwo);
        }
        System.out.println("Part 2: "+ resultAnswerPartTwo.length());


    }

    // StringBuilder: "result = result + ..." har safar butun satrni nusxalardi (O(n^2))
    String lookAndSay(String text){
        StringBuilder result = new StringBuilder(text.length() * 2);
        int i = 0;
        while (i < text.length()) {
            char digit = text.charAt(i);
            int j = i;
            while (j < text.length() && text.charAt(j) == digit) j++;
            result.append(j - i).append(digit);
            i = j;
        }
        return result.toString();
    }



}