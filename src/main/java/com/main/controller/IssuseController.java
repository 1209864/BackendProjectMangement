package com.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.main.DTO.IssueDTO;
import com.main.model.Issue;
import com.main.model.User;
import com.main.request.IssueRequest;
import com.main.responce.authResponce;
import com.main.service.IssuseService;
import com.main.service.UserService;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/issues")
public class IssuseController {

	
	@Autowired
	private IssuseService issueService;
	
	@Autowired
	private UserService userService;
	
	@GetMapping("/{issueId}")
	public ResponseEntity<Issue> getIssuseById(@PathVariable Long issueId) throws Exception {
		return ResponseEntity.ok(issueService.getIssueById(issueId));
	}
	
	@GetMapping("/project/{projectId}")
	public ResponseEntity<List<Issue>> getIssuseByProjectId(@PathVariable Long projectId) throws Exception {
		return ResponseEntity.ok(issueService.getIssueByProjectId(projectId));
	}
	
	
	@PostMapping
	public ResponseEntity<IssueDTO> createIssue(@RequestBody IssueRequest issue,
	        @RequestHeader("Authorization") String token)
	        throws Exception {

	    User tokenUser = userService.findUserProfileByJwt(token);
	    User user = userService.findUserById(tokenUser.getId());

	   

	        Issue createdIssue = issueService.createIssue(issue, tokenUser);
	        IssueDTO issueDTO = new IssueDTO();
	        issueDTO.setDescription(createdIssue.getDescription());
	        issueDTO.setDueDate(createdIssue.getDueDate());
	        issueDTO.setId(createdIssue.getId());
	        issueDTO.setPriority(createdIssue.getPriorityID());
	        issueDTO.setProject(createdIssue.getProject());
	        issueDTO.setProjectID(createdIssue.getProjectID());
	        issueDTO.setStatus(createdIssue.getStatus());
	        issueDTO.setTitle(createdIssue.getTitle());
	        issueDTO.setTags(createdIssue.getTags());
	        issueDTO.setAssignee(createdIssue.getAssignee());

	        return ResponseEntity.ok(issueDTO);
	   

	  
	}

	@DeleteMapping("/{issueId}")
	public ResponseEntity<authResponce> deleteIssue(@PathVariable Long issueId,
	        @RequestHeader("Authorization") String token)
	        throws Exception {

	    User user = userService.findUserProfileByJwt(token);
	    issueService.deleteIssue(issueId, user.getId());

	    authResponce res = new authResponce();
	    res.setMessage("Issue deleted");

	    return ResponseEntity.ok(res);
	}

	
	@PutMapping("/{issueId}/assignee/{userId}")
	public ResponseEntity<Issue> addUserToIssue(@PathVariable Long issueId,
	        @PathVariable Long userId)
	        throws Exception {

	    Issue issue = issueService.addUserToIssue(issueId, userId);

	    return ResponseEntity.ok(issue);
	}
	
	@PutMapping("/{issueId}/status/{status}")
	public ResponseEntity<Issue> updateIssueStatus(
	        @PathVariable String status,
	        @PathVariable Long issueId) throws Exception {

	    Issue issue = issueService.updateStatus(issueId, status);
	    return ResponseEntity.ok(issue);
	}


}
