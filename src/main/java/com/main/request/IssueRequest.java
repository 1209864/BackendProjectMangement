package com.main.request;

import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IssueRequest {
	private String title;

	private String description;

	private String status;

	private Long projectId;

	private String priority;

	private LocalDate dueDate;
	
	 private List<String> tags;

	
}
