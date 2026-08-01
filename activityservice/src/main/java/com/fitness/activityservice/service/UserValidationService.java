package com.fitness.activityservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Service
@RequiredArgsConstructor
@Slf4j

//used to check if the userid given in activity service
//is valid against the database of the user service
public class UserValidationService {
    private final WebClient userServiceWebClient;
    public boolean validateUser(String userId)
    {
        log.info("Calling user validation API for userid: {}",userId);
        try
        {

            return Boolean.TRUE.equals(userServiceWebClient.get()
                    .uri("/api/users/{userId}/validate", userId)
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block());
        }
        catch(WebClientResponseException e)
        {
            if(e.getStatusCode().value() == 404)
                throw new RuntimeException("user not found"+ userId);
            else if(e.getStatusCode().value()==400)
                throw new RuntimeException("Invalid Request:" +userId);
        }
        return false;
    }


}
