package com.sioms.network;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client{
    public static void main(String[] args) {
        try(Socket socket = new Socket("localhost", 5000)){
            System.out.println("Connected to server: "+socket.getLocalPort());

            //Read user input
            BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in));

            //Receive server message
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            //Send messages to the server
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            String message;

            while(true){
                System.out.print("Enter message: ");
                message = keyboard.readLine();

                if(message == null || message.equalsIgnoreCase("exit"))
                    break;

                //Send message
                output.println(message);

                //Receive response
                String response = input.readLine();

                System.out.println("Server: "+response);
            }

        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}