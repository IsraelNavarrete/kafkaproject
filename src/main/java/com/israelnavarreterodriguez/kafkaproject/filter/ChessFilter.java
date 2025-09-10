package com.israelnavarreterodriguez.kafkaproject.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

import static com.israelnavarreterodriguez.kafkaproject.config.ConfigConstants.GENERIC_TOPIC;

@Slf4j
public class ChessFilter extends OncePerRequestFilter {


    public ChessFilter(@Autowired KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    private KafkaTemplate<String, String> kafkaTemplate;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        log.info("New request recieved");

        filterChain.doFilter(request, response);

        log.info("Sending info to kafka after completing request");

        //Dummy send only as example
        kafkaTemplate.send(GENERIC_TOPIC, String.valueOf(response.getStatus()));
    }
}
