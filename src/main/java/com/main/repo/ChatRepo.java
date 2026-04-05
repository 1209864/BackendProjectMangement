package com.main.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.main.model.Chat;

@Repository
public interface ChatRepo extends JpaRepository<Chat,Long>{

}
