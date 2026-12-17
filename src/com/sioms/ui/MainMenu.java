package com.sioms.ui;

import com.sioms.Main;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.List;


public class MainMenu{
    public static void main(String[] args){
//        String text = "A😍B";

//       List<Integer> numbers = List.of(70, 85, 90, 65, 95);
//
//       int sum = numbers.stream()
//               .mapToInt(Integer::intValue)
//               .sum();
//
//       double average = numbers.stream()
//               .mapToInt(Integer::intValue)
//               .average()
//               .orElse(0.0);
//
//       int max = numbers.stream()
//               .mapToInt(Integer::intValue)
//               .max()
//               .orElse(0);
//
//       int min = numbers.stream().mapToInt(Integer::intValue).min().orElse(0);
//
//        System.out.println(sum);
//        System.out.println(average);
//        System.out.println(max);
//        System.out.println(min);

//        double salary = 250000.5678;
//        String val = String.format("$%,.3f%n", salary);
//        System.out.println(val);
//
//        double amount = 1500000.50;
//        String str = String.format("#%,.2f", amount);
//        System.out.println(str);

        BigInteger number = new BigInteger("10");
        number = number.add(BigInteger.valueOf(10));
        System.out.println(number);
    }

    public static BigInteger factorial(int number){
        BigInteger result = BigInteger.ONE;

        for(int i = 1; i <= number; i++){
            result = result.multiply(BigInteger.valueOf(i));
        }

        return result;
    }

    public static String parsePhoneNumber(String phoneNumber){
        int spaceIndex = phoneNumber.indexOf(" ");
        int dashIndex = phoneNumber.indexOf("-");
        if(spaceIndex == -1 || dashIndex == -1) return "Wrong phone Number format";

        String areaCode = phoneNumber.substring(0, spaceIndex);
        String exchange = phoneNumber.substring(spaceIndex+1, dashIndex);
        String lineNumber = phoneNumber.substring(dashIndex+1);

        return areaCode+" : "+exchange+" : "+lineNumber;
    }

    public static int compareTo(String text1, String text2){
        return text1.compareTo(text2);
    }

    public static String strip(String text){
        return text.strip();
    }

    public static void displayMainMenu(){
        System.out.println("Welcome To Smart Inventory and Order Management System");
        System.out.println("1. Are you new here? Sign up.");
        System.out.println("2. Login");
        System.out.println("3. Forgot password");
    }
}