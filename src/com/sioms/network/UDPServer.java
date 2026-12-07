package com.sioms.network;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class UDPServer{
    public static void main(String[] args) {
        try(DatagramSocket socket = new DatagramSocket(5001)){
            byte[] buffer = new byte[1024];
            System.out.println("UDP server is waiting...");
            while(true){
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);

                String message = new String(packet.getData(), packet.getOffset(), packet.getLength());
                System.out.println(message);
            }
        }catch (Exception ex){
            System.out.println(ex.getMessage());
        }
    }
}