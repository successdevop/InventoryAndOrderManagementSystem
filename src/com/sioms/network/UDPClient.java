package com.sioms.network;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;

public class UDPClient{
    public static void main(String[] args) {
        try(DatagramSocket socket = new DatagramSocket()){
            String message = "Hello UDP Server";
            byte[] data = message.getBytes(StandardCharsets.UTF_8);

            InetAddress address = InetAddress.getByName("localhost");
            DatagramPacket packet = new DatagramPacket(data, data.length, address, 5001);
            socket.send(packet);
            System.out.println("UDP message sent");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}