package com.israelnavarreterodriguez.kafkaproject.model;

import lombok.*;

import java.io.Serializable;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Record implements Serializable {
    private int win;
    private int loss;
    private int draw;
    private int time_per_move;
    private double timeout_percent;

    // Getters and setters
}

