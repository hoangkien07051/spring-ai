package com.navidev.ai.spring_ai_demo.service;

import com.google.gson.Gson;
import com.navidev.ai.spring_ai_demo.dto.*;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.content.Media;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(ChatClient.Builder builder) {
        chatClient = builder.build();
    }

    public String chat(ChatRequest request) {
        return chatClient.prompt(request.message()).call().content();
    }

    public String chatSystemPrompt(ChatRequest request) {
        SystemMessage systemMessage = new SystemMessage("""
                You are Navidev AI""");

        UserMessage userMessage = new UserMessage(request.message());

        Prompt prompt = new Prompt(systemMessage, userMessage);

        return chatClient.prompt(prompt).call().content();
    }

    public String chatMedia(MultipartFile file, String message) {
        Media media = Media.builder().mimeType(MimeTypeUtils.parseMimeType(file.getContentType())).data(file.getResource()).build();

        return chatClient.prompt()
                .user(promptUserSpec
                    -> promptUserSpec.media(media)
                    .text(message)
                )
                .call()
                .content();

    }

    public LicensePlate chatDetectLicensePlate(MultipartFile file) {
        Media media = Media.builder().mimeType(MimeTypeUtils.parseMimeType(file.getContentType())).data(file.getResource()).build();

        return chatClient.prompt()
                .user(promptUserSpec
                        -> promptUserSpec.media(media)
                        .text("Biển số xe trong ảnh này là gì?")
                )
                .call()
                .entity(LicensePlate.class);
    }

    public String chatDetectChatgpt(String imageUrl, String apiKey) {
//        String json = """
//            {
//                 "model": "gpt-4o-mini",
//                 "messages": [
//                       {
//                             "role": "user",
//                             "content": [
//                                 {
//                                     "type": "image_url",
//                                     "image_url": {
//                                         "url": "https://api.baoan-anphat.vn/uploads/f-1754298205076-764844050.jpg"
//                                     }
//                                 },
//                                 {
//                                     "type": "text",
//                                     "text": "Nội dung của biển số xe này là gì? format: <Biển số xe>"
//                                 }
//                             ]
//                       }
//                 ]
//           }
//        """;
        try {
            RestTemplate restTemplate = new RestTemplate();
            String url = "https://api.openai.com/v1/chat/completions";

            ImageUrlChatGptRequest imageUrlChatGptRequest = new ImageUrlChatGptRequest(imageUrl);
            ContentChatGptRequest content1 = new ContentChatGptRequest("image_url", null, imageUrlChatGptRequest);
            ContentChatGptRequest content2 = new ContentChatGptRequest("text", "Nội dung của biển số xe này là gì? format: <Biển số xe>", null);
            List<ContentChatGptRequest> contentList = new ArrayList<>();
            contentList.add(content1);
            contentList.add(content2);
            List<MessagesChatGptRequest> messages = new ArrayList<>();
            messages.add(new MessagesChatGptRequest("user", contentList));
            ChatGptRequest requestBody = new ChatGptRequest("gpt-3.5-turbo", messages); // gpt-3.5-turbo, gpt-4o-mini

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(apiKey);
            Gson gson = new Gson();
            HttpEntity<String> request = new HttpEntity<>(gson.toJson(requestBody), headers);

            ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
            System.out.println(response.getBody());
            return response.getBody();
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public String chatDetectGroq(String imageUrl, String apiKey) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            String url = "https://api.groq.com/openai/v1/chat/completions";

            String jsonBody = String.format("""
                {
                    "model": "meta-llama/llama-4-scout-17b-16e-instruct",
                    "messages": [{
                        "role": "user",
                        "content": "%s Biển số xe trong ảnh này là gì"
                    }]
                }
            """, imageUrl);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(apiKey);
            Gson gson = new Gson();
            HttpEntity<String> request = new HttpEntity<>(jsonBody, headers);

            ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
            System.out.println(response.getBody());
            return response.getBody();
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public String chatChatgpt(String message, String apiKey) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            String url = "https://api.openai.com/v1/chat/completions";


            ContentChatGptRequest content2 = new ContentChatGptRequest("text", message, null);
            List<ContentChatGptRequest> contentList = new ArrayList<>();
            contentList.add(content2);
            List<MessagesChatGptRequest> messages = new ArrayList<>();
            messages.add(new MessagesChatGptRequest("user", contentList));
            ChatGptRequest requestBody = new ChatGptRequest("gpt-4o-mini", messages); // gpt-3.5-turbo, gpt-4o-mini

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(apiKey);
            Gson gson = new Gson();
            HttpEntity<String> request = new HttpEntity<>(gson.toJson(requestBody), headers);

            ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
            System.out.println(response.getBody());
            return response.getBody();
        } catch (Exception e) {
            return e.getMessage();
        }

    }

    public String chatDetectGemini() {
        return "";
    }
}
