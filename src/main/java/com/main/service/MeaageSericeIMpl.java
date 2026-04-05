package com.main.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.main.model.Chat;
import com.main.model.Message;
import com.main.model.User;
import com.main.repo.MessageRepo;
import com.main.repo.UserRepo;

@Service
public class MeaageSericeIMpl implements MessageService{

	@Autowired
 private	ProjectService projectService;
	
	@Autowired
private	MessageRepo messageRepository ;
	
	@Autowired
private	UserRepo userRepository;

	@Override
	public Message sendMessage(long senderId, long projectId, String content) throws Exception {
		  User sender = userRepository.findById(senderId)
		            .orElseThrow(() -> new Exception("User not found with id: " + senderId));

		    Chat chat = projectService.getProjectById(projectId).getChat();

		    Message message = new Message();
		    message.setContent(content);
		    message.setSender(sender);
		    message.setCreatedAt(LocalDateTime.now());
		    message.setChat(chat);

		    Message savedMessage = messageRepository.save(message);

		    chat.getMessages().add(savedMessage);
		    return savedMessage;
	}

	@Override
	public List<Message> getMessagesByProjectId(long projectId) throws Exception {
		Chat chat = projectService.getChatByProjectId(projectId);

		List<Message> findByChatIdOrderByCreatedAtAsc =
		        messageRepository.findByChatIdOrderByCreatedAtAsc(chat.getId());

		return findByChatIdOrderByCreatedAtAsc;

	}

}
