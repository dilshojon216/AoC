package day4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class  Day4{
    private final String taskInput;
    public Day4(String input){
        this.taskInput=input;
    }


    public void solution(){
        try {

            solution1(taskInput);
            solution2(taskInput);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    static void  solution1(String data){
        int counter = 0;
        while (true) {
            String hash = md5(data + counter);
            assert hash != null;
            if (isStartsWithFiveZeros(hash)) {
                break;
            }
            counter++;
        }

        System.out.println("Part 1: " +counter);
    }

    static void  solution2(String data){
        int counter = 0;
        while (true) {
            String hash = md5(data + counter);
            assert hash != null;
            if (isStartsWithSixZeros(hash)) {
                break;
            }
            counter++;
        }

        System.out.println("Part 2: " +counter);

    }

    static String md5(String data) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hashBytes = md.digest(data.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                hexString.append(String.format("%02x", b));
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            return null;
        }
    }
    static boolean isStartsWithSixZeros(String data) {
        return data.startsWith("000000");
    }
    static boolean isStartsWithFiveZeros(String data) {
        return data.startsWith("00000");
    }


}