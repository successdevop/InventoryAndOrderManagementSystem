package com.sioms.network;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MultiClientServer{
    public static void main(String[] args) {
        try(ServerSocket serverSocket = new ServerSocket(5000);
            ExecutorService executor = Executors.newFixedThreadPool(20)){
            System.out.println("Multithreaded server started...");

            while(true){
                Socket socket = serverSocket.accept();
                System.out.println("New client connected: "+socket.getInetAddress());

                executor.submit(()->handleClient(socket));

            }
        }catch (IOException ex){
            System.out.println(ex.getMessage());
        }
    }

    public static void handleClient(Socket socket) {
        try {
            // Reads client message
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            // Print client message
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            String message;
            while ((message = bufferedReader.readLine()) != null) {
                System.out.println("Client says: " + message);

                output.println("server received: " + message);
            }
        }catch(IOException ex){
            System.out.println(ex);
        }
    }
}