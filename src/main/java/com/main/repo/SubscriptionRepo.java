package com.main.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.main.model.Subscription;

public interface SubscriptionRepo extends JpaRepository<Subscription,Long> {

	
	Subscription findByUserId(Long userId);
}
