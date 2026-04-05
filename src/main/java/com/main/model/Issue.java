package com.main.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.ManyToAny;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Issue {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long id;
	
	private String title;
	private String description;
	private String status;
	private String priorityID;
	private Long projectID;
	private LocalDate dueDate;
	@ElementCollection
	private List<String> tags = new ArrayList<>();
	
	@ManyToOne
    private User assignee;
	
	@JsonIgnore
	@ManyToOne
	private Project project;
	
	@JsonIgnore
	@OneToMany(mappedBy = "issue",cascade = CascadeType.ALL,orphanRemoval = true)
	private List<Comments> comments = new ArrayList<>();
}



