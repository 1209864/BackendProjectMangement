package com.main.service;

import java.util.List;

import org.hibernate.jdbc.Expectations;
import org.springframework.stereotype.Service;

import com.main.model.Chat;
import com.main.model.Project;
import com.main.model.User;


public interface ProjectService {

	Project createProject(Project project,User user)  throws Exception;
	
	 List<Project> getProjectByTeam(User user,String category,String tag)  throws Exception;
	 
	 Project getProjectById(Long projectId) throws Exception;
	 
	 void deleteProject(Long projectId,long userId) throws Exception;
	 
	 Project updateProject(Project updateProject , long id)  throws Exception;
	 
	 void addUserToProject(long ProjectId,Long userId) throws Exception;
	 
	 void removeUserToProject(long ProjectId,Long userId) throws Exception;
	 
	 Chat getChatByProjectId(long projectId) throws Exception;
	 
	 List<Project> searchProjects(String KeyWord,User user) throws Exception;
	 
	 
}
