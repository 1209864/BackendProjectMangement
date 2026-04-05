package com.main.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.main.model.Comments;

public interface CommentRepo extends JpaRepository<Comments,Long> {

	
	public List<Comments> findByIssueId(long issueId);
}
