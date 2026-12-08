package com.sioms.utility;

import java.util.Scanner;

public class InputUtil{
    private static final Scanner scanner = new Scanner(System.in);

    public static String readString(){
        return scanner.nextLine().strip();
    }

    public static String readNonEmptyString(){
        while(true){
            String value = readString();
            if(!value.isEmpty()) return value;
            System.out.println("This field cannot be empty");
        }
    }

    public static String readNonEmptyStringPrompt(String prompt){
        while(true){
            System.out.println(prompt);
            String value = readString();
            if(!value.isEmpty()) return value;
            System.out.println("This field cannot be empty");
        }
    }

    public static int readIntPrompt(String prompt, int min, int max){
        while(true){
            String value = readNonEmptyStringPrompt(prompt);
            try{
                int number = Integer.parseInt(value);
                if(number>=min && number <= max) return number;
                System.out.println("Enter a number between "+min+" and "+max);
            }catch (NumberFormatException e){
                System.out.println("Please enter a valid whole number: "+e.getMessage());
            }
        }
    }

    public static int readInt(){
        while(true){
            try {
                String stringVal = scanner.nextLine();
                return Integer.parseInt(stringVal);
            }catch (NumberFormatException e){
                System.out.println("Please enter a whole number");
            }
        }
    }
}