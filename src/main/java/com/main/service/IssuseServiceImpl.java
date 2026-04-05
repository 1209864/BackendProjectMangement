package com.main.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.main.model.Issue;
import com.main.model.Project;
import com.main.model.User;
import com.main.repo.IssueRepo;
import com.main.request.IssueRequest;

@Service
public class IssuseServiceImpl implements IssuseService{

	@Autowired
	private IssueRepo issueRepo;
	
	@Autowired
     private	ProjectService projectService;
	
	
	@Autowired
	UserService userservice;
	
	@Override
	public Issue getIssueById(Long issueId) throws Exception {
		Optional<Issue> issue = issueRepo.findById(issueId);
		if (issue.isPresent()) {
			return issue.get();
		}
		throw new Exception("No issues Found with issueId"+ issueId);
	}

	@Override
	public List<Issue> getIssueByProjectId(Long projectId) throws Exception {
        
		return issueRepo.findByProjectID(projectId);
	}

	@Override
	public Issue createIssue(IssueRequest issue, User userid) throws Exception {
     Project project = projectService.getProjectById(issue.getProjectId());
     
     Issue issue2 = new Issue();
     
     issue2.setTitle(issue.getTitle());
     issue2.setDescription(issue.getDescription());
     issue2.setDueDate(issue.getDueDate());
     issue2.setStatus(issue.getStatus());
     issue2.setPriorityID(issue.getPriority());
     issue2.setProjectID(issue.getProjectId());
     issue2.setProject(project);
     issue2.setTags(issue.getTags());
		return issueRepo.save(issue2);
	}

	@Override
	public void deleteIssue(Long issueId, Long userid) throws Exception {
	     getIssueById(issueId);
	     
		 issueRepo.deleteById(issueId);;
	}

	@Override
	public Issue addUserToIssue(Long issueId, Long userId) throws Exception {
	   User user = userservice.findUserById(userId);
	   Issue isuIssue = getIssueById(issueId);
	   isuIssue.setAssignee(user);
	   
		return issueRepo.save(isuIssue);
	}

	@Override
	public Issue updateStatus(Long issueId, String status) throws Exception {
		Issue issue = getIssueById(issueId);
		issue.setStatus(status);
	
		return issueRepo.save(issue);
	}

}
