package com.sioms.ui;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class MainMenu{
    public static void main(String[] args){
//        String text = "A😍B";
      StringBuilder builder = new StringBuilder(1000);
        builder.append("I love java so much");
        System.out.println(builder.length());
        System.out.println(builder.capacity());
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

    public void EmployeeAccountCreation(){}
}