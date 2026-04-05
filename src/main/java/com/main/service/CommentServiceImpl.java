package com.main.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.main.model.Comments;
import com.main.model.Issue;
import com.main.model.User;
import com.main.repo.CommentRepo;
import com.main.repo.IssueRepo;
import com.main.repo.UserRepo;

@Service
public class CommentServiceImpl implements CommentService {

	
	@Autowired
	UserRepo userRepository;
	
	@Autowired
	IssueRepo issueRepository;
	
	@Autowired
     CommentRepo  commentRepository;
	
	@Override
	public Comments createComment(Long issueId, Long userId, String content) throws Exception {
	    Optional<Issue> issueOptional = issueRepository.findById(issueId);
	    Optional<User> userOptional = userRepository.findById(userId);

	    if (issueOptional.isEmpty()) {
	        throw new Exception("issue not found with id " + issueId);
	    }
	    if (userOptional.isEmpty()) {
	        throw new Exception("user not found with id " + userId);
	    }

	    Issue issue = issueOptional.get();
	    User user = userOptional.get();

	    Comments comment = new Comments();

	    comment.setIssue(issue);
	    comment.setUser(user);
	    comment.setDateTime(LocalDateTime.now());
	    comment.setContent(content);

	    Comments savedComment = commentRepository.save(comment);

	    issue.getComments().add(savedComment);

	    return savedComment;
	}


	@Override
	public void deleteComment(Long commentId, Long userId) throws Exception {
		Optional<Comments> commentOptional = commentRepository.findById(commentId);
		Optional<User> userOptional = userRepository.findById(userId);

		if (commentOptional.isEmpty()) {
		    throw new Exception("comment not found with id " + commentId);
		}
		if (userOptional.isEmpty()) {
		    throw new Exception("user not found with id " + userId);
		}

		Comments comment = commentOptional.get();
		User user = userOptional.get();

		if (comment.getUser().equals(user)) {
		    commentRepository.delete(comment);
		} else {
		    throw new Exception("User does not have permission to delete this comment!");
		}

		
	}

	@Override
	public List<Comments> findCommentByIssueId(Long issueId) {
	
		return commentRepository.findByIssueId(issueId);
	}

	

	
	
}
