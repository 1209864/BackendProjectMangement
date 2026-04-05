package com.main.service;

import java.util.List;
import java.util.Optional;

import com.main.model.Issue;
import com.main.model.User;
import com.main.request.IssueRequest;

import jdk.jshell.spi.ExecutionControl.UserException;

public interface IssuseService {

	
	Issue getIssueById(Long issueId) throws Exception;

	List<Issue> getIssueByProjectId(Long projectId) throws Exception;

	Issue createIssue(IssueRequest issue, User userid)
	        throws UserException, Exception;

	

	void deleteIssue(Long issueId, Long userid)
	        throws UserException, Exception;
 
	
	Issue addUserToIssue(Long issueId, Long userId) throws Exception;

	Issue updateStatus(Long issueId, String status) throws Exception;

}
