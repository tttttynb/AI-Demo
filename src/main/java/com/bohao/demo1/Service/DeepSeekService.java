package com.bohao.demo1.Service;

import cn.hutool.http.HttpRequest;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class DeepSeekService {
    @Value("${deepseek.api-key}")
    private String apiKey;

    @Value("${deepseek.api-url}")
    private String apiUrl;

    @Value("${deepseek.model}")
    private String modelName;

    /**
     * 发送文本给 DeepSeek 并获取回答
     * @param userMessage 用户的提问
     * @return AI 的回答文本
     */
    public String chatWithDeepSeek(String userMessage) {
        // 1. 组装符合 OpenAI 规范的 JSON 请求体
        JSONObject requestBody = JSONUtil.createObj()
                .set("model", modelName)
                .set("messages", JSONUtil.createArray()
                        //role为 user 表示用户说的话
                        .set(JSONUtil.createObj().set("role", "user").set("content", userMessage))
                )// false 表示非流式输出（一次性返回全部结果）
                .set("stream", false);
        //2.发送post请求
        String responseJson = HttpRequest.post(apiUrl)
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .body(requestBody.toString())
                .execute()
                .body();
        // 3. 解析返回的 JSON 结果
        // 返回格式类似：{"choices": [{"message": {"content": "你好！"}}]}
        try {
            JSONObject responseObj = JSONUtil.parseObj(responseJson);
            JSONArray choices = responseObj.getJSONArray("choices");
            JSONObject firstChoice = choices.getJSONObject(0);
            JSONObject message = firstChoice.getJSONObject("message");
            return message.getStr("content");
        } catch (Exception e) {
            // 如果出错，把原始返回结果打印出来方便排查
            System.err.println("API调用异常，原始返回：" + responseJson);
            return "抱歉，系统调用大模型失败，请检查配置或网络。";
        }
    }
}
