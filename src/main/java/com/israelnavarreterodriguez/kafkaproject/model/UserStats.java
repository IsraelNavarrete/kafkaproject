package com.israelnavarreterodriguez.kafkaproject.model;

import lombok.*;

import java.io.Serializable;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserStats implements Serializable{

    private GameStats chess_daily;
    private GameStats chess960_daily;
    private GameStats chess_blitz;
    private RatingProgressStats tactics;
    private RatingProgressStats lessons;
    private PuzzleRushStats puzzle_rush;

}

