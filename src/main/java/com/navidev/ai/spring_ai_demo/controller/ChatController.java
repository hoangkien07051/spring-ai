package com.navidev.ai.spring_ai_demo.controller;

import com.navidev.ai.spring_ai_demo.dto.ChatRequest;
import com.navidev.ai.spring_ai_demo.dto.LicensePlate;
import com.navidev.ai.spring_ai_demo.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ChatController {

    @Autowired
    ChatService chatService;

    @PostMapping("/chat")
    String chat(@RequestBody ChatRequest request){
        return chatService.chat(request);
    }

    @PostMapping("/chat-system-prompt")
    String chatSystemPrompt(@RequestBody ChatRequest request){
        return chatService.chatSystemPrompt(request);
    }

    @PostMapping("/chat-media")
    String chatMedia(@RequestParam("file") MultipartFile file, @RequestParam("message") String message){
        return chatService.chatMedia(file, message);
    }

    /**
     * Detect với các thông tin cấu hình trong file application.yml
     * Gemini
     * @param file
     * @return
     */
    @PostMapping("/chat-detect-license-plate")
    List<LicensePlate> chatDetectLicensePlate(@RequestParam("file") MultipartFile file){
        List<LicensePlate> licensePlates = new ArrayList<>();
        LicensePlate plate = chatService.chatDetectLicensePlate(file);
        licensePlates.add(plate);
        return licensePlates;
    }

    /**
     * Detect sử dụng chatGPT
     * API Key được lấy từ trang web https://platform.openai.com/settings/organization/api-keys
     * Bạn cần login với tài khoản của mình nhé
     * @param imageUrl
     * @param apiKey
     * @return
     */
    @PostMapping("/chat-detect-chatgpt")
    String chatDetectChatgpt(@RequestParam("image_url") String imageUrl, @RequestParam("api_key") String apiKey){
        return chatService.chatDetectChatgpt(imageUrl, apiKey);
    }

    /**
     * Api Key được lấy từ trang web https://console.groq.com/
     * Groq không hỗ trợ hình ảnh
     * @param imageUrl
     * @param apiKey
     * @return
     */
    @PostMapping("/chat-detect-groq")
    String chatDetectGroq(@RequestParam("image_url") String imageUrl, @RequestParam("api_key") String apiKey){
        return chatService.chatDetectGroq(imageUrl, apiKey);
    }

    /**
     * API chat thông thường cùng chatGPT
     * @param message
     * @param apiKey
     * @return
     */
    @PostMapping("/chat-chatgpt")
    String chatChatgpt(@RequestParam("message") String message, @RequestParam("api_key") String apiKey){
        return chatService.chatChatgpt(message, apiKey);
    }

    @PostMapping("/chat-detect-gemini")
    String chatDetectGemini(){
        return chatService.chatDetectGemini();
    }
}
