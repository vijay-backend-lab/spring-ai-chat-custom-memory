package com.vijay.spring.boot.ai.spring_ai_chat.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.ai.chat.memory.ChatMemoryRepository;
import org.springframework.ai.chat.messages.Message;
import org.springframework.stereotype.Repository;
import org.springframework.util.Assert;

/**
 * This implementation is based on the Spring AI library's
 * InMemoryChatMemoryRepository and is intended only as a sample/reference
 * implementation.
 *
 * Replace this in-memory storage with a persistent data store suitable for your
 * application requirements, such as a SQL database (PostgreSQL, MySQL, etc.) or
 * a NoSQL database (Cassandra, elasticsearch, etc.).
 * 
 * Table schema for SQL databases:
 * <p>
 * CREATE TABLE chat_memory ( id BIGSERIAL PRIMARY KEY, chat_id VARCHAR(255) NOT
 * NULL, content TEXT NOT NULL, type VARCHAR(20) NOT NULL, created_at TIMESTAMP
 * NOT NULL DEFAULT CURRENT_TIMESTAMP );
 * 
 * CREATE INDEX idx_chat_memory_chat_id ON chat_memory(chat_id);
 * 
 * CREATE INDEX idx_chat_memory_conversation_time ON chat_memory(chat_id,
 * created_at);
 * <p>
 */
@Repository
public class CustomChatMemoryRepository implements ChatMemoryRepository {

	Map<String, List<Message>> chatMemoryStore = new ConcurrentHashMap<>();

	@Override
	public List<String> findConversationIds() {
		return new ArrayList<>(this.chatMemoryStore.keySet());
	}

	@Override
	public List<Message> findByConversationId(String conversationId) {
		Assert.hasText(conversationId, "conversationId cannot be null or empty");
		List<Message> messages = this.chatMemoryStore.get(conversationId);
		return messages != null ? new ArrayList<>(messages) : List.of();
	}

	@Override
	public void saveAll(String conversationId, List<Message> messages) {
		Assert.hasText(conversationId, "conversationId cannot be null or empty");
		Assert.notNull(messages, "messages cannot be null");
		Assert.noNullElements(messages, "messages cannot contain null elements");
		this.chatMemoryStore.put(conversationId, messages);
	}

	@Override
	public void deleteByConversationId(String conversationId) {
		Assert.hasText(conversationId, "conversationId cannot be null or empty");
		this.chatMemoryStore.remove(conversationId);
	}
}