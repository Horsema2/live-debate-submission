package com.live.controller;

import com.live.common.core.domain.R;
import com.live.domain.Debate;
import com.live.domain.Vote;
import com.live.service.DebateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * 辩论相关接口
 * @author Mzh
 */
@RestController
@RequestMapping("/api")
@CrossOrigin
public class DebateController {

    @Autowired
    private DebateService debateService;

    /**
     * 获取辩论主题
     */
    @GetMapping("/debate-topic")
    public R<Debate> getDebateTopic() {
        return R.ok(debateService.getDebate());
    }

    /**
     * 获取投票数据
     */
    @GetMapping("/votes")
    public R<Vote> getVotes() {
        return R.ok(debateService.getVotes());
    }

    /**
     * 用户投票
     */
    @PostMapping("/user-vote")
    public R<Map<String, Object>> userVote(@RequestBody Map<String, String> params) {
        String userId = params.get("userId");
        String side = params.get("side");

        boolean success = debateService.userVote(userId, side);
        Map<String, Object> result = new HashMap<>();
        result.put("success", success);
        result.put("votes", debateService.getVotes());

        return success ? R.ok(result) : R.fail("已经投过票了");
    }
}
