package com.live.service;

import com.live.domain.*;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 辩论业务服务类
 * 使用内存存储实现Mock数据
 *
 * @author Mzh
 */
@Service
public class DebateService {

    private static final Debate DEBATE = new Debate();
    private static final Vote VOTE = new Vote();
    private static final LiveStatus LIVE_STATUS = new LiveStatus();
    private static final Map<String, UserVote> USER_VOTES = new HashMap<>();
    private static final List<AiContent> AI_CONTENTS = new ArrayList<>();
    private static final List<User> USERS = new ArrayList<>();
    private static final AtomicInteger AI_ID_COUNTER = new AtomicInteger(1);
    private static final AtomicInteger USER_ID_COUNTER = new AtomicInteger(1);

    static {
        DEBATE.setTopic("如果有一个能一键消除痛苦的按钮，你会按吗？");
        DEBATE.setLeftSide("正方");
        DEBATE.setRightSide("反方");
        VOTE.setLeftVotes(0);
        VOTE.setRightVotes(0);
        LIVE_STATUS.setIsLive(false);
        LIVE_STATUS.setStatus("stopped");

        // Mock AI内容
        AiContent ai1 = new AiContent();
        ai1.setId("ai1");
        ai1.setContent("AI分析：正方观点更具说服力");
        ai1.setType("analysis");
        ai1.setTimestamp(System.currentTimeMillis());
        ai1.setLikes(10);
        AI_CONTENTS.add(ai1);

        // Mock用户
        User user1 = new User();
        user1.setId("user1");
        user1.setNickname("测试用户");
        user1.setAvatar("https://example.com/avatar.jpg");
        user1.setOpenid("mock_openid_123");
        user1.setCreateTime(System.currentTimeMillis());
        USERS.add(user1);
    }

    /**
     * 获取辩论信息
     */
    public Debate getDebate() {
        return DEBATE;
    }

    /**
     * 更新辩论信息
     */
    public void updateDebate(Debate newDebate) {
        DEBATE.setTopic(newDebate.getTopic());
        DEBATE.setLeftSide(newDebate.getLeftSide());
        DEBATE.setRightSide(newDebate.getRightSide());
    }

    /**
     * 获取投票数据
     */
    public Vote getVotes() {
        return VOTE;
    }

    /**
     * 更新投票数据
     */
    public void updateVotes(Vote newVote) {
        VOTE.setLeftVotes(newVote.getLeftVotes());
        VOTE.setRightVotes(newVote.getRightVotes());
    }

    /**
     * 用户投票
     * @param userId 用户ID
     * @param side 投票方向：left/right
     * @return 是否投票成功
     */
    public boolean userVote(String userId, String side) {
        if (USER_VOTES.containsKey(userId)) {
            return false;
        }
        UserVote userVote = new UserVote();
        userVote.setUserId(userId);
        userVote.setSide(side);
        userVote.setTimestamp(System.currentTimeMillis());
        USER_VOTES.put(userId, userVote);

        if ("left".equals(side)) {
            VOTE.setLeftVotes(VOTE.getLeftVotes() + 1);
        } else {
            VOTE.setRightVotes(VOTE.getRightVotes() + 1);
        }
        return true;
    }

    /**
     * 获取直播状态
     */
    public LiveStatus getLiveStatus() {
        return LIVE_STATUS;
    }

    /**
     * 开始直播
     */
    public void startLive() {
        LIVE_STATUS.setIsLive(true);
        LIVE_STATUS.setStatus("live");
        LIVE_STATUS.setStartTime(System.currentTimeMillis());
    }

    /**
     * 停止直播
     */
    public void stopLive() {
        LIVE_STATUS.setIsLive(false);
        LIVE_STATUS.setStatus("stopped");
    }

    /**
     * 获取 AI内容列表
     */
    public List<AiContent> getAiContents() {
        return AI_CONTENTS;
    }

    /**
     * 创建 AI内容
     */
    public AiContent createAiContent(String content, String type) {
        AiContent ai = new AiContent();
        ai.setId("ai" + AI_ID_COUNTER.getAndIncrement());
        ai.setContent(content);
        ai.setType(type);
        ai.setTimestamp(System.currentTimeMillis());
        ai.setLikes(0);
        AI_CONTENTS.add(ai);
        return ai;
    }

    /**
     * 获取用户列表
     */
    public List<User> getUsers() {
        return USERS;
    }

    /**
     * 微信登录
     * @param code 微信授权码
     * @return 用户信息
     */
    public User wechatLogin(String code) {
        User user = new User();
        user.setId("user" + USER_ID_COUNTER.getAndIncrement());
        user.setNickname("微信用户" + USER_ID_COUNTER.get());
        user.setAvatar("https://example.com/avatar.jpg");
        user.setOpenid("mock_openid_" + code);
        user.setCreateTime(System.currentTimeMillis());
        USERS.add(user);
        return user;
    }
}
