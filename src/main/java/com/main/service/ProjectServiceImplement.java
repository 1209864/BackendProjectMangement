package com.main.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.main.ProjectmanagementsystemApplication;
import com.main.model.Chat;
import com.main.model.Project;
import com.main.model.User;
import com.main.repo.Projectrepo;

@Service
public class ProjectServiceImplement implements ProjectService {

    private final ProjectmanagementsystemApplication projectmanagementsystemApplication;

	@Autowired
	private Projectrepo projectrepo;
	
	@Autowired
	
	private UserService userService;
	
	@Autowired
	private ChatService chatService;

    ProjectServiceImplement(ProjectmanagementsystemApplication projectmanagementsystemApplication) {
        this.projectmanagementsystemApplication = projectmanagementsystemApplication;
    }
	
	@Override
	public Project createProject(Project project, User user) throws Exception {
	Project craeteProject1 = new Project();
	craeteProject1.setOwner(user);
	craeteProject1.setTags(project.getTags());
	craeteProject1.setName(project.getName());
	craeteProject1.setCategory(project.getCategory());
	craeteProject1.setDescription(project.getDescription());
	craeteProject1.getTeam().add(user);
    
	Project savedProject = projectrepo.save(craeteProject1);
	
	Chat chat = new Chat();
	chat.setProject(savedProject);
	
	Chat projectChat = chatService.createChat(chat);
	savedProject.setChat(projectChat);
	
		return savedProject;
	}

	@Override
	public List<Project> getProjectByTeam(User user, String category, String tag) throws Exception {
		List<Project> projects = projectrepo.findByTeamContainingOrOwner(user, user);
		if (category!=null) {
			projects = projects.stream().filter(p->p.getCategory().equals(category))
					.collect(Collectors.toList());
		}
		if (tag!=null) {
			projects = projects.stream().filter(p->p.getTags().contains(tag))
					.collect(Collectors.toList());
		}
		return projects;
	}

	@Override
	public Project getProjectById(Long projectId) throws Exception {
		Optional<Project> optional = projectrepo.findById(projectId);
		if (optional.isEmpty()) {
		  throw new Exception(" Project Not Found ");
		}
		return optional.get();
	}

	@Override
	public void deleteProject(Long projectId, long userId) throws Exception {
		
		getProjectById(projectId);
		projectrepo.deleteById(projectId);
	}

	@Override
	public Project updateProject(Project updateProject, long id) throws Exception {
	Project project = getProjectById(id);
	
	project.setName(updateProject.getName());
	project.setDescription(updateProject.getDescription());
	project.setTags(updateProject.getTags());

		return projectrepo.save(project);
	}

	@Override
	public void addUserToProject(long ProjectId, Long userId) throws Exception {

	    Project project = getProjectById(ProjectId);
	    User user = userService.findUserById(userId);

	    for(User member : project.getTeam()){
	        if(member.getId() == userId){
	            return;
	        }
	    }

	    project.getChat().getUsers().add(user);
	    project.getTeam().add(user);
	    projectrepo.save(project);

	    System.out.println("----------- " + !project.getTeam().contains(user));
	}
	@Override
	public void removeUserToProject(long ProjectId, Long userId) throws Exception {
		Project project = getProjectById(ProjectId);
		User user = userService.findUserById(userId);
		if (!project.getTeam().contains(user)) {
			project.getChat().getUsers().remove(user);
			project.getTeam().remove(user);
		}
		
		projectrepo.save(project);
		
	}

	@Override
	public Chat getChatByProjectId(long projectId) throws Exception {
	    
		Project project = getProjectById(projectId);
	
		
		
		return project.getChat();
	}

	@Override
	public List<Project> searchProjects(String keyword, User user) throws Exception {
	    
		String partialName =keyword;
		List<Project> projects = projectrepo.findByNameContainingAndTeamContaining(partialName, user);
		
		return projects;
	}

	

}
