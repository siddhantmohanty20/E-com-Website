package com.siddhant.ecom_project.service;

import org.springframework.ai.image.ImageModel;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Base64;

@Service
public class AiImageGenService {

    @Autowired
    private ImageModel imageModel;

    @Value("${spring.ai.openai.api-key}")
    private String apiKey;

    public byte[] generateImage(String imagePrompt) {
        OpenAiImageOptions options = OpenAiImageOptions.builder()
                .model("gpt-image-1")
                .quality("medium")
                .width(1024)
                .height(1024)
                .N(1)
                .build();

        ImageResponse response =
                imageModel.call(new ImagePrompt(imagePrompt, options));

        String b64 =
                response.getResult().getOutput().getB64Json();

        if (b64 == null) {
            throw new RuntimeException("No image data returned");
        }

        return Base64.getDecoder().decode(b64);
    }
}