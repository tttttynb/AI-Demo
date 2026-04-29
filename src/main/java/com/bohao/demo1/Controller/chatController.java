package com.bohao.demo1.Controller;

import com.bohao.demo1.DTO.ChatRequestDTO;
import com.bohao.demo1.Service.DeepSeekService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class chatController {
    @Autowired
    private DeepSeekService deepSeekService;

    /**
     * 接收请求并调用 AI
     * 接口地址：POST http://localhost:8080/api/chat/ask
     */
    @PostMapping("/ask")
    public String askAI(@RequestBody ChatRequestDTO request) {
        //1.获取参数
        String prompt = request.getPrompt();
        //2.判空检验
        if (prompt == null || prompt.trim().isEmpty()) {
            return "提问不能为空！";
        }
        // 3. 调用 Service 获取 AI 回答并返回
        return deepSeekService.chatWithDeepSeek(prompt);
    }

}
