package com.live.domain;

import lombok.Data;

@Data
public class AiContent {
    private String id;
    private String content;
    private String type;
    private Long timestamp;
    private Integer likes;
}
