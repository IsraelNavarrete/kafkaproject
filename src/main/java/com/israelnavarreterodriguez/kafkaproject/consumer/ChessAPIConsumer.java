package com.israelnavarreterodriguez.kafkaproject.consumer;

import com.israelnavarreterodriguez.kafkaproject.model.FunctionalException;
import com.israelnavarreterodriguez.kafkaproject.model.User;
import com.israelnavarreterodriguez.kafkaproject.model.UserStats;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.net.URISyntaxException;

@Repository
@Slf4j
public class ChessAPIConsumer {

    public ChessAPIConsumer(@Autowired RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    private final RestTemplate restTemplate;

    private static final String CHESS_BASE_URL = "https://api.chess.com/pub/";

    public User retrieveUserProfile(String username) throws URISyntaxException, FunctionalException {

        URI uri = new URI(CHESS_BASE_URL + "player/" + username);

        HttpEntity<Void> entity = new HttpEntity<>(new HttpHeaders());

        try {
            ResponseEntity<User> chessResponse = restTemplate.exchange(uri, HttpMethod.GET, entity, User.class);

            User response = chessResponse.getBody();

            if (response == null) {
                throw new FunctionalException("No response received", HttpStatus.NOT_FOUND);
            }

            return response;

        } catch (HttpClientErrorException e) {
            log.error("Unexpected error calling chess api: ", e);
            return null;
        }

    }

    public UserStats retrieveUserStats(String username) throws URISyntaxException, FunctionalException {

        URI uri = new URI(CHESS_BASE_URL + "player/" + username + "/stats");

        HttpEntity<Void> entity = new HttpEntity<>(new HttpHeaders());

        try {
            ResponseEntity<UserStats> chessResponse = restTemplate.exchange(uri, HttpMethod.GET, entity, UserStats.class);

            UserStats response = chessResponse.getBody();

            if (response == null) {
                throw new FunctionalException("No response received", HttpStatus.NOT_FOUND);
            }

            return response;

        } catch (HttpClientErrorException e) {
            log.error("Unexpected error calling chess api: ", e);
            return null;
        }

    }

}
