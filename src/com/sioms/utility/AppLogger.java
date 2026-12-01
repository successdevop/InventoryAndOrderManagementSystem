package com.sioms.utility;

import java.io.IOException;
import java.util.logging.*;

public class AppLogger{
    private static final Logger rootLogger = Logger.getLogger("");

    public static void setup(){
        System.setProperty("java.util.logging.SimpleFormatter.format",
                "%1$tY-%1$tm-%1$td %1$tH:%1$tM:%1$tS [%4$-7s] %2$s - %5$s%6$s%n");

        rootLogger.setLevel(Level.ALL);

        for (Handler handler : rootLogger.getHandlers()){
            handler.setLevel(Level.ALL);
        }

        try{
            FileHandler fileHandler = new FileHandler("app.log", true);
            fileHandler.setFormatter(new SimpleFormatter());
            fileHandler.setLevel(Level.ALL);
            rootLogger.addHandler(fileHandler);
        }catch(IOException ex){
            rootLogger.log(Level.SEVERE, "failed to initialize log file", ex);
        }
    }
}