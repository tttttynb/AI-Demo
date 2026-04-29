package com.bohao.demo1.DTO;

import lombok.Data;

@Data
public class ChatRequestDTO {
    // 接收用户的提问文本
    private String prompt;
}
