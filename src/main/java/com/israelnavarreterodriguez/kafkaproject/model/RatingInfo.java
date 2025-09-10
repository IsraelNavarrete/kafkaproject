package com.israelnavarreterodriguez.kafkaproject.model;

import lombok.*;

import java.io.Serializable;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RatingInfo implements Serializable {
    private long date;
    private int rating;
    private int rd; // the Glicko "RD" value used to calculate ratings changes

}

