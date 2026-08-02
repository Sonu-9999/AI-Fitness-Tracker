package com.fitness.aiservice.service;

import lombok.AllArgsConstructor;
import lombok.Builder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.Map;

@Service

public class GeminiService {

    private final WebClient webclient = WebClient.builder().build();
    @Value("${GEMINI_API_URL}")
    private String geminiApiUrl;
    @Value("${GEMINI_API_KEY}")
    private String geminiApiKey;

    
    public String getAnswer(String question)
    {
        System.out.println("URL: " + geminiApiUrl);
        System.out.println("KEY: " + geminiApiKey);
        //structure the request according to what gemini api accepts
        Map<String,Object> requestBody=Map.of(
                "contents",new Object[] {
                        Map.of("parts",new Object[]{
                                Map.of("text",question)
                        })
                }
        );
        try {
            String response = webclient.post()
                    .uri(geminiApiUrl + "?key=" + geminiApiKey)
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            return response;
        } catch (WebClientResponseException e) {
            System.out.println("Status: " + e.getStatusCode());
            System.out.println("Body: " + e.getResponseBodyAsString());
            throw e;
        }
    }

}
