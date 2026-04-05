package com.main.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.main.model.PlanType;
import com.main.model.Subscription;
import com.main.model.User;
import com.main.repo.SubscriptionRepo;

@Service
public class SubscriptionServiceImpl implements SubscriptionService {

	@Autowired
	SubscriptionRepo subscriptionRepository;
	
	@Autowired
private UserService userService;
	
	@Override
	public Subscription crearteSubscription(User user) {
	
		Subscription subscription = new Subscription();

		subscription.setUser(user);
		subscription.setSubscriptionStartDate(LocalDate.now());
		subscription.setSubscriptionEndDate(LocalDate.now().plusMonths(6));
		subscription.setIsvalid(true);
		subscription.setPlantype(PlanType.FREE);

		return subscriptionRepository.save(subscription);

	}

	@Override
	public Subscription getUserSubscription(Long userId) throws Exception {
		Subscription subscription = subscriptionRepository.findByUserId(userId);
		if (!isValid(subscription)) {
			subscription.setPlantype(PlanType.FREE);
			subscription.setSubscriptionEndDate(LocalDate.now().plusMonths(12));
			subscription.setSubscriptionStartDate(LocalDate.now());
		}
			return subscriptionRepository.save(subscription);
		
	}

	@Override
	public Subscription upgradeSubscription(Long userId, PlanType planType) {
		Subscription subscription = subscriptionRepository.findByUserId(userId);
		subscription.setPlantype(planType);
		subscription.setPlantype(planType);
		subscription.setSubscriptionStartDate(LocalDate.now());
		if (planType.equals(planType.ANNUALLY)) {
			subscription.setSubscriptionEndDate(LocalDate.now().plusMonths(12));
		}else {
			subscription.setSubscriptionEndDate(LocalDate.now().plusMonths(1));
		}
		return subscriptionRepository.save(subscription);
	}

	@Override
	public boolean isValid(Subscription subscription) {
		if (subscription.getPlantype().equals(PlanType.FREE)) {
			return true;
		}
		
		LocalDate endDate = subscription.getSubscriptionEndDate();
		LocalDate currentDate = LocalDate.now();

		return endDate.isAfter(currentDate) || endDate.isEqual(currentDate);

	}

}
