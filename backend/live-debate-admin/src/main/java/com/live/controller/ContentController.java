package com.live.controller;

import com.live.common.core.domain.R;
import com.live.domain.AiContent;
import com.live.domain.User;
import com.live.service.DebateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * AI内容和用户管理接口
 * @author Mzh
 */
@RestController
@RequestMapping("/api")
@CrossOrigin
public class ContentController {

    @Autowired
    private DebateService debateService;

    /**
     * 获取AI内容列表
     */
    @GetMapping("/admin/ai-content")
    public R<List<AiContent>> getAiContents() {
        return R.ok(debateService.getAiContents());
    }

    /**
     * 创建AI内容
     */
    @PostMapping("/admin/ai-content")
    public R<AiContent> createAiContent(@RequestBody Map<String, String> params) {
        String content = params.get("content");
        String type = params.getOrDefault("type", "analysis");
        AiContent ai = debateService.createAiContent(content, type);
        return R.ok(ai);
    }

    /**
     * 获取用户列表
     */
    @GetMapping("/admin/users")
    public R<List<User>> getUsers() {
        return R.ok(debateService.getUsers());
    }

    /**
     * 微信登录
     */
    @PostMapping("/wechat-login")
    public R<User> wechatLogin(@RequestBody Map<String, String> params) {
        String code = params.get("code");
        User user = debateService.wechatLogin(code);
        return R.ok(user);
    }
}
