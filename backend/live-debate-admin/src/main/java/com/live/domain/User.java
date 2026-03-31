package com.live.domain;

import lombok.Data;

@Data
public class User {
    private String id;
    private String nickname;
    private String avatar;
    private String openid;
    private Long createTime;
}
