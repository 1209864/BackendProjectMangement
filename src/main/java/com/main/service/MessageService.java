package com.main.service;

import java.util.List;

import com.main.model.Message;

public interface MessageService {

	Message sendMessage(long senderId,long chatId,String content) throws Exception;
	
	List<Message> getMessagesByProjectId(long projectId) throws Exception;
}
