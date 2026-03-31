package com.live.domain;

import lombok.Data;

@Data
public class LiveStatus {
    private Boolean isLive;
    private String status;
    private Long startTime;
}
