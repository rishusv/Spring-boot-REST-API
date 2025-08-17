package com.clr.httprequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.IOException;


//@Component // for IOC
//public class Okhttp implements CommandLineRunner {
//    private final OkHttpClient okhttp = new OkHttpClient();
//
//    @Override
//    public void run(String... args) throws Exception {
//        System.out.println("Okhttp start");
//
//        String url = "http://localhost:8080";
//        String response = makeRequest(url);
//
//        System.out.println("Response: " + response);
//    }
//
//    private String makeRequest(String url) throws IOException {
//        Request request = new Request.Builder().url(url).build();
//
//        try (Response response = okhttp.newCall(request).execute()) {
//            return response.body().string();
//        }
//    }
//}

//@Component
//public class Okhttp implements CommandLineRunner {
//    private final OkHttpClient okhttp = new OkHttpClient();
//
//    @Override
//    public void run(String... args) throws Exception {
//        System.out.println("Okhttp start");
//
//        String url = "https://fakestoreapi.com/products";
//
//        Request request = new Request.Builder()
//                .url(url)
//                .build();
//
//        try (Response response = okhttp.newCall(request).execute()) {
//            String responseBody = response.body().string();
//            System.out.println("Response: " + responseBody);
//        }
//    }
//}

@Component
public class Okhttp implements CommandLineRunner {
    private final OkHttpClient okhttp = new OkHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Okhttp start");

        String url = "https://fakestoreapi.com/products";

        Request request = new Request.Builder()
                .url(url)
                .build();

        try (Response response = okhttp.newCall(request).execute()) {
            String responseBody = response.body().string();

            // Pretty print if JSON
            if (responseBody.trim().startsWith("{") || responseBody.trim().startsWith("[")) {
                Object json = mapper.readValue(responseBody, Object.class);
                ObjectWriter writer = mapper.writerWithDefaultPrettyPrinter();
                System.out.println("Formatted Response:\n" + writer.writeValueAsString(json));
            } else {
                System.out.println("Response: " + responseBody);
            }
        }
    }
}