package com.main.service;

import com.main.model.PlanType;

import com.main.model.Subscription;
import com.main.model.User;

public interface SubscriptionService {

	Subscription crearteSubscription(User user);
	
	Subscription getUserSubscription(Long userId) throws Exception;
	Subscription upgradeSubscription(Long userId, PlanType planType);

	boolean isValid(Subscription subscription);

	
}
