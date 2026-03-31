package com.live.domain;

import lombok.Data;

@Data
public class UserVote {
    private String userId;
    private String side;
    private Long timestamp;
}
