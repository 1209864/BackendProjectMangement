package com.main.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;
@Data
@Entity
public class Subscription {
@Id
@GeneratedValue(strategy = GenerationType.AUTO)
	private long id;
	private LocalDate subscriptionStartDate;
	private LocalDate subscriptionEndDate;
	
	private PlanType plantype;
	
	private boolean isvalid;
	
	@OneToOne
	private User user;
}
