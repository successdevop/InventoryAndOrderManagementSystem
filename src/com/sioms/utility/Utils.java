package com.sioms.utility;

import com.sioms.config.Config;
import com.sioms.exceptions.AppExceptionHandler;

import java.util.UUID;

import static com.sioms.config.Config.*;
import static com.sioms.utility.InputUtil.readNonEmptyStringPrompt;


public class Utils{

    public static UUID generateID(){
        return UUID.randomUUID();
    }

    public static void clearConsole() throws InterruptedException {
        Thread.sleep(3000);

        for (int i = 0; i < 25; i++) {
            System.out.println();
        }
    }

    public static String validateStringLength(String prompt){
        while(true){

            String name = readNonEmptyStringPrompt(prompt);

            if (!(name.strip().length() < Config.MIN_STRING_LENGTH)){
                return name;
            }

            System.out.println("input must be at least 3 characters long");
        }
    }

    public static String validatePhoneNumber(String phoneNumber) throws AppExceptionHandler {
        // Remove common spaces, dashes, or parentheses before processing
        String cleaned = phoneNumber.replaceAll("[\\s\\-()]", "");

        boolean isMatches = PHONE_NUMBER_PATTERN.matcher(cleaned).matches();

        if(!isMatches){
            throw new AppExceptionHandler("Invalid phone number");
        }

        return phoneNumber;
    }

    public static String validateEmail(String email) throws AppExceptionHandler {
        boolean isMatches = EMAIL_PATTERN.matcher(email).matches();
        if(!isMatches){
            throw new AppExceptionHandler("Invalid email");
        }

        return email.toLowerCase();
    }

    public static String validatePassword(String password) throws AppExceptionHandler {

        boolean isMatches = PASSWORD_PATTERN.matcher(password).matches();
        if(!isMatches)
            throw new AppExceptionHandler("Invalid password");

        return password;
    }
}