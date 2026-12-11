package com.sioms.data;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.stream.Stream;

public class DatabaseEngine{
    private static DatabaseEngine instance = null;
    private static final Path storageDirectory = Path.of("data");

    private DatabaseEngine() throws IOException {
        Files.createDirectories(storageDirectory);
        loadFromFile();
    }

    public static synchronized <T> void saveToFile(T entity, Path storageFile) throws IOException{
        Path file = storageDirectory.resolve(storageFile).normalize();

        try(
                FileOutputStream fileOutputStream = new FileOutputStream(file.toFile());
                ObjectOutputStream output = new ObjectOutputStream(fileOutputStream)
        ){
            output.writeObject(entity);
        }
    }

    public static synchronized <T> boolean updateFile(T entity, Path storageFile) throws IOException {
        Path file = storageDirectory.resolve(storageFile).normalize();
        Path tempFile = Paths.get(storageFile+".tmp");

        try(ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(tempFile.toFile()))){
            outputStream.writeObject(entity);
        }

        Files.move(tempFile, file, StandardCopyOption.REPLACE_EXISTING,
                StandardCopyOption.ATOMIC_MOVE);
        return true;
    }

    public static synchronized <T> boolean deleteFromFile(T entity, Path storageFile) throws IOException {
        Path file = storageDirectory.resolve(storageFile).normalize();
        Path tempFile = Paths.get(storageFile+".tmp");

        try(ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(tempFile.toFile()))){
            outputStream.writeObject(entity);
        }

        Files.move(tempFile, file, StandardCopyOption.REPLACE_EXISTING,
                StandardCopyOption.ATOMIC_MOVE);
        return true;
    }

    @SuppressWarnings("unchecked")
    private <T> void loadFromFile() throws IOException {

        try(Stream<Path> stream = Files.list(DatabaseEngine.storageDirectory)){
            stream.filter(Files::isRegularFile).forEach(file->{
                try(ObjectInputStream objectInputStream = new ObjectInputStream(Files.newInputStream(file.toFile().toPath()))){
                    T entity = (T) objectInputStream.readObject();
                } catch (IOException | ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
            });
        }
    }

    public static synchronized DatabaseEngine getInstance() throws IOException {
        if(instance == null){
            instance = new DatabaseEngine();
        }

        return instance;
    }
}