package com.main.service;

import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;


public interface EmailService {

	void sendEmailWithToken(String userEmail , String link) throws MessagingException;
}
