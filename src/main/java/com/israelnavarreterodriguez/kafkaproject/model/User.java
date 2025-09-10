package com.israelnavarreterodriguez.kafkaproject.model;

import lombok.*;

import java.io.Serializable;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User implements Serializable {
    private String id;
    private String url;
    private String username;
    private int playerId;
    private String title;
    private String status;
    private String name;
    private String avatar;
    private String location;
    private String country;
    private long joined;
    private long lastOnline;
    private int followers;
    private boolean isStreamer;
    private String twitchUrl;
    private int fide;
}
