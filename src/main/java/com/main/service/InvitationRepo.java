package com.main.service;

import org.springframework.data.jpa.repository.JpaRepository;

import com.main.model.Invitation;

public interface InvitationRepo extends  JpaRepository<Invitation,Long>{

	Invitation findByToken(String token);
	
	Invitation findByEmail(String userEmail);
}
