package com.israelnavarreterodriguez.kafkaproject.model;

import lombok.*;

import java.io.Serializable;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PuzzleRushStats implements Serializable {
    private PuzzleRushScore daily;
    private PuzzleRushScore best;

}

