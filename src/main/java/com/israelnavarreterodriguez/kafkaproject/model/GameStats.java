package com.israelnavarreterodriguez.kafkaproject.model;

import lombok.*;

import java.io.Serializable;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GameStats implements Serializable {

    private RatingInfo last;
    private BestGame best;
    private Record record;
    private TournamentStats tournament;

}

