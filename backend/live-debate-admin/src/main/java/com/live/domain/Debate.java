package com.live.domain;

import lombok.Data;

/**
 * 辩论
 * @author Mzh
 */
@Data
public class Debate {

    /**
     * 辩论主题
      */
    private String topic;

    /**
     * 左边debate
     */
    private String leftSide;

    /**
     * 右边debate
     */
    private String rightSide;
}
