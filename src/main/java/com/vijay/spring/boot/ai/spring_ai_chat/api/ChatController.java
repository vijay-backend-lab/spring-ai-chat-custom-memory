package com.vijay.spring.boot.ai.spring_ai_chat.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vijay.spring.boot.ai.spring_ai_chat.service.ChatCustomMemoryService;

/**
 * Controller exposing patient-related APIs.
 */
@RestController
@RequestMapping(path = "/api", produces = MediaType.APPLICATION_JSON_VALUE)
public class ChatController {
    
    @Autowired
    ChatCustomMemoryService chatMemoryService;
    
    @PostMapping("/chat/{chatId}")
    public String chat(@PathVariable("chatId") String chatId, @RequestBody String msg) {
    	if(msg == null || msg.isEmpty()) {
			return "Message cannot be empty";
		}
    	if(chatId == null || chatId.isEmpty()) {
    		return "Chat ID cannot be empty";
    	}
    	System.out.println("Chat endpoint called, invoking ChatService..." + msg);
    	String chat = chatMemoryService.chat(msg, chatId);
    	System.out.println("ChatService response: " + chat);
    	return chat;
    }

}
