package com.israelnavarreterodriguez.kafkaproject.model;

import lombok.*;

import java.io.Serializable;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BestGame implements Serializable {
    private long date;
    private int rating;
    private String game; // URL al juego

    // Getters and setters
}

