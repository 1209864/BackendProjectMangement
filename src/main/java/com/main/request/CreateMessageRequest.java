package com.main.request;

import lombok.Data;

@Data
public class CreateMessageRequest {

	Long senderId;
	
	String content ;
	
	long projectId;
	
	
}
