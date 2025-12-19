package com.siddhant.ecom_project.service;

import org.springframework.ai.image.ImageModel;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class AiImageGenService {

    @Autowired
    private ImageModel imageModel;

    public byte[] generateImage(String imagePrompt) {
        OpenAiImageOptions options = OpenAiImageOptions.builder()
                .N(1)
                .width(1024)
                .height(1024)
                .quality("standard")
                .responseFormat("url")
                .model("dall-e-3")
                .build();

        ImageResponse response = imageModel.call( new ImagePrompt(imagePrompt, options));
        String imageUrl = response.getResult().getOutput().getUrl();

        //First you download the image from the url and then open stream it and read all the bytes (Although this method is going to get deprecated)
//        try {
//            return new URL(imageUrl) //creates a java.net object pointing to the resource
//                    .openStream() //opens a network connection to the given resource and returns an inputStream to read the data from it
//                    .readAllBytes();
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(imageUrl))
                    .build();
            HttpResponse<byte[]> httpResponse = client.send(request, HttpResponse.BodyHandlers.ofByteArray());
            if (httpResponse.statusCode() == 200) {
                return httpResponse.body();
            } else {
                throw new IOException("Failed to download image: " + httpResponse.statusCode());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
