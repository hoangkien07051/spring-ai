package com.navidev.ai.spring_ai_demo.dto;

import java.util.List;

public record ChatGptRequest(String model, List<MessagesChatGptRequest> messages) {
}
