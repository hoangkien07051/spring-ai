package com.navidev.ai.spring_ai_demo.dto;

import java.util.List;

public record MessagesChatGptRequest(String role, List<ContentChatGptRequest> content) {
}
