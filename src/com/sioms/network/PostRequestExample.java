package com.sioms.network;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class PostRequestExample{
    public static void main(String[] args) {
        try(HttpClient httpClient = HttpClient.newHttpClient()){
            String json = """
                    {
                        "name": "John",
                        "email": "john@example.com"
                    }
                    """;

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://jsonplaceholder.typicode.com/users"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("Status: "+response.statusCode());
            System.out.println("Response: "+response.body());
        }catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}