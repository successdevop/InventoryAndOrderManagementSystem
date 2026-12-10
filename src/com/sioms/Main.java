package com.sioms;

import com.sioms.data.DatabaseEngine;
import com.sioms.exceptions.AppExceptionHandler;
import com.sioms.ui.MainMenu;

import java.io.*;

import static com.sioms.config.Config.DATABASE_FILE;
import static com.sioms.utility.InputUtil.readIntPrompt;


public class Main{
    public static void main(String[] args) throws AppExceptionHandler, IOException {
        DatabaseEngine.getInstance();
        boolean running = true;

        while(running){
            MainMenu.displayMainMenu();
            int choice = readIntPrompt("Select an option (0 - 3): ", 0, 3);

            try{
                switch (choice){
                    case 1:
                        break;
                    case 2:
                        break;
                    case 3:
                        break;
                    case 0:
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid number option: "+choice);
                }
            }catch(Exception e){
                throw new AppExceptionHandler("\n"+e.getMessage(), e);
            }
        }

        String currentDirectory = System.getProperty("user.dir");
        System.out.println(currentDirectory);
    }
}