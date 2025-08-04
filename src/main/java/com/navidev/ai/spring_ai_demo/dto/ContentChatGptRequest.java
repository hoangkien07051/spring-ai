package com.navidev.ai.spring_ai_demo.dto;

public record ContentChatGptRequest(String type, String text, ImageUrlChatGptRequest image_url) {
}
