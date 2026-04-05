package com.main.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.main.model.Chat;
import com.main.repo.ChatRepo;

@Service
public class ChatServiceImpl implements ChatService{

	@Autowired
 private ChatRepo chatRepo;
	
	@Override
	public Chat createChat(Chat chat) {
		
		return chatRepo.save(chat);
	}

}
