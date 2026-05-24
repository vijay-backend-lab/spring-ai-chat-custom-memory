package com.vijay.spring.boot.ai.spring_ai_chat.service;

import java.util.List;

import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vijay.spring.boot.ai.spring_ai_chat.repository.CustomChatMemoryRepository;

import jakarta.annotation.PostConstruct;

@Service
public class ChatCustomMemoryService {

	@Autowired
	private ChatModel chatModel;

	@Autowired
	private CustomChatMemoryRepository chatMemoryRepository;

	private ChatMemory chatMemory;

	@PostConstruct
	public void init() {
		this.chatMemory = MessageWindowChatMemory.builder().chatMemoryRepository(chatMemoryRepository).maxMessages(20)
				.build();
	}

	public String chat(String message, String chatId) {
	
		// Add the user message to the chat memory
		UserMessage userMessage = new UserMessage(message);
		this.chatMemory.add(chatId, userMessage);

		// Retrieve the conversation history for the given chat ID
		List<Message> messages = chatMemory.get(chatId);

		// Call the chat model with the conversation history and get the response
		ChatResponse response = chatModel.call(new Prompt(messages));
		chatMemory.add(chatId, response.getResult().getOutput());
		
		return response.getResult().getOutput().getText();
	}

}
