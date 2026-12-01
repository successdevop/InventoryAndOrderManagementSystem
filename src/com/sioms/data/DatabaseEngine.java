package com.sioms.data;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class DatabaseEngine{

    private DatabaseEngine() throws IOException {
        Files.createDirectories(Path.of("data"));
    }

    public static synchronized <T> void saveToFile(T entity, String filePath) throws IOException{
        try(
                FileOutputStream fileInput = new FileOutputStream(filePath);
                ObjectOutputStream output = new ObjectOutputStream(fileInput)
        ){
            output.writeObject(entity);
        }
    }
}