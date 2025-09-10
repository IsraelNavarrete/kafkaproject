package com.israelnavarreterodriguez.kafkaproject.model;

import lombok.*;

import java.io.Serializable;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TournamentStats implements Serializable {
    private int count;
    private int withdraw;
    private int points;
    private int highest_finish;

}

