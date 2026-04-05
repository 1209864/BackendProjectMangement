package com.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.main.model.Comments;
import com.main.model.User;
import com.main.request.CreateCommentRequest;
import com.main.responce.MessageResponce;
import com.main.service.CommentService;
import com.main.service.UserService;

@RestController
@RequestMapping("/api/comments")
public class CommentController {
	
	@Autowired
	UserService userService;
	
	@Autowired
	CommentService commentService;

	@PostMapping()
	public ResponseEntity<Comments> createComment(
	        @RequestBody CreateCommentRequest req,
	        @RequestHeader("Authorization") String jwt) throws Exception {
	    User user = userService.findUserProfileByJwt(jwt);
	    Comments createdComment = commentService.createComment(
	    		req.getIssueId(), 
	    		user.getId(), 
	    		req.getContent());
	    return new ResponseEntity<>(createdComment, HttpStatus.CREATED);
	}
	
	
	
	@DeleteMapping("/{commentId}")
	public ResponseEntity<MessageResponce> deleteComment(@PathVariable Long commentId,

	        @RequestHeader("Authorization") String jwt) throws Exception {

	    User user = userService.findUserProfileByJwt(jwt);
	    commentService.deleteComment(commentId, user.getId());
	    MessageResponce res = new MessageResponce();
	    res.setMessage("comment deleted successfully");
	    return new ResponseEntity<>(res, HttpStatus.OK);
	}

	@GetMapping("/{issueId}")
	public ResponseEntity<List<Comments>> getCommentsByIssueId(@PathVariable Long issueId) {
	    List<Comments> comments = commentService.findCommentByIssueId(issueId);
	    return new ResponseEntity<>(comments, HttpStatus.OK);
	}


}
