package com.sioms.network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class ApplicationServer{
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Server is waiting for clients...");

            //wait for client to connect
            Socket socket = serverSocket.accept();

            System.out.println("Connected: "+socket.getInetAddress());

            //Receive messages from client
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            //Send messages to client
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            String message;

            while((message = bufferedReader.readLine()) != null){
                System.out.println("Client says: "+message);

                output.println("Server received: "+message);
            }

            socket.close();
            serverSocket.close();
        } catch(IOException ex){
            System.out.println(ex.getMessage());
        }
    }
}