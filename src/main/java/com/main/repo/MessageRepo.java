package com.main.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.main.model.Message;

@Repository
public interface MessageRepo extends JpaRepository<Message, Long>{
	List<Message> findByChatIdOrderByCreatedAtAsc(Long chatId);

}
