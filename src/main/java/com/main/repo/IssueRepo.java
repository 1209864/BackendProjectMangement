package com.main.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.main.model.Issue;

@Repository
public interface IssueRepo extends JpaRepository<Issue,Long> {

	
	public List<Issue> findByProjectID(Long projectId);
}
