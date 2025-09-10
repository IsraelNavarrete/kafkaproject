package com.israelnavarreterodriguez.kafkaproject.model;

import lombok.*;

import java.io.Serializable;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RatingProgressStats implements Serializable {
    private RatingPoint highest;
    private RatingPoint lowest;

}

