package com.sioms.network;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HttpClientExample {
    public static void main(String[] args) {
        try(
            HttpClient httpClient = HttpClient.newHttpClient();
        ){
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create("https://jsonplaceholder.typicode.com/users/1"))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println("Status: "+response.statusCode());

            System.out.println("Response: "+response.body());
        }catch(Exception e){
            System.out.println(e.getMessage());
        }

    }
}