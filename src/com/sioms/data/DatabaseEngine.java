package com.sioms.data;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class DatabaseEngine{
    private static final Path storageDirectory = Path.of("data");

    private DatabaseEngine() throws IOException {
        Files.createDirectories(storageDirectory);
    }

    public static synchronized <T> void saveToFile(T entity, Path storageFile) throws IOException{
        try(
                FileOutputStream fileInput = new FileOutputStream(storageDirectory+"/"+storageFile, true);
                ObjectOutputStream output = new ObjectOutputStream(fileInput)
        ){
            output.writeObject(entity);
        }
    }
}