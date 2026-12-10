package com.sioms.utility;

import java.util.UUID;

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
}