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

    @PostMapping("/chat-detect-license-plate")
    List<LicensePlate> chatDetectLicensePlate(@RequestParam("file") MultipartFile file){
        List<LicensePlate> licensePlates = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            LicensePlate plate = chatService.chatDetectLicensePlate(file);
            licensePlates.add(plate);
        }
        return licensePlates;
    }

    @PostMapping("/chat-detect-chatgpt")
    String chatDetectChatgpt(@RequestParam("image_url") String imageUrl, @RequestParam("api_key") String apiKey){
        return chatService.chatDetectChatgpt(imageUrl, apiKey);
    }

    @PostMapping("/chat-chatgpt")
    String chatChatgpt(@RequestParam("message") String message, @RequestParam("api_key") String apiKey){
        return chatService.chatChatgpt(message, apiKey);
    }

    @PostMapping("/chat-detect-gemini")
    String chatDetectGemini(){
        return chatService.chatDetectGemini();
    }
}
