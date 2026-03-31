package com.live.controller;

import com.live.common.core.domain.R;
import com.live.domain.Debate;
import com.live.domain.LiveStatus;
import com.live.domain.Vote;
import com.live.service.DebateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * 管理后台接口
 * @author Mzh
 */
@RestController
@RequestMapping("/api/admin")
@CrossOrigin
public class AdminController {

    @Autowired
    private DebateService debateService;

    /**
     * 获取后台首页数据
     */
    @GetMapping("/dashboard")
    public R<Map<String, Object>> getDashboard() {
        Map<String, Object> dashboard = new HashMap<>();
        dashboard.put("debate", debateService.getDebate());
        dashboard.put("votes", debateService.getVotes());
        dashboard.put("liveStatus", debateService.getLiveStatus());
        dashboard.put("totalUsers", 100);
        dashboard.put("onlineUsers", 50);
        return R.ok(dashboard);
    }

    /**
     * 获取投票数据
     */
    @GetMapping("/votes")
    public R<Vote> getVotes() {
        return R.ok(debateService.getVotes());
    }

    /**
     * 更新投票数据
     */
    @PutMapping("/votes")
    public R<Vote> updateVotes(@RequestBody Vote newVote) {
        debateService.updateVotes(newVote);
        return R.ok(debateService.getVotes());
    }

    /**
     * 获取辩论信息
     */
    @GetMapping("/debate")
    public R<Debate> getDebate() {
        return R.ok(debateService.getDebate());
    }

    /**
     * 更新辩论信息
     */
    @PutMapping("/debate")
    public R<Debate> updateDebate(@RequestBody Debate newDebate) {
        debateService.updateDebate(newDebate);
        return R.ok(debateService.getDebate());
    }

    /**
     * 开始直播
     */
    @PostMapping("/live/start")
    public R<LiveStatus> startLive() {
        debateService.startLive();
        return R.ok(debateService.getLiveStatus());
    }

    /**
     * 停止直播
     */
    @PostMapping("/live/stop")
    public R<LiveStatus> stopLive() {
        debateService.stopLive();
        return R.ok(debateService.getLiveStatus());
    }

    /**
     * 获取直播状态
     */
    @GetMapping("/live/status")
    public R<LiveStatus> getLiveStatus() {
        return R.ok(debateService.getLiveStatus());
    }
}
