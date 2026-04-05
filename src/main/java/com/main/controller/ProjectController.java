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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.main.model.Chat;
import com.main.model.Invitation;
import com.main.model.Project;
import com.main.model.User;
import com.main.request.InviteRequest;
import com.main.responce.MessageResponce;
import com.main.service.InvitationService;
import com.main.service.ProjectService;
import com.main.service.UserService;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

	@Autowired
	private ProjectService projectService;
	
	@Autowired
  private	UserService userservice;
	
	
	@Autowired
	private InvitationService invitationService;
	
	@GetMapping
	public ResponseEntity<List<Project>> getProject (
			@RequestParam(required = false) String category,
			@RequestParam(required = false) String tag,
			  @RequestHeader("Authorization") String jwt ) throws Exception{
		
		User user = userservice.findUserProfileByJwt(jwt);
		List<Project> projects = projectService.getProjectByTeam(user, category, tag);
		
		return new ResponseEntity<>(projects,HttpStatus.OK);
		
	}
	
	@GetMapping("/{projectId}")
	public ResponseEntity<Project> getProjectById (
			@PathVariable long projectId,
			  @RequestHeader("Authorization") String jwt ) throws Exception{
		
		User user = userservice.findUserProfileByJwt(jwt);
		Project projects = projectService.getProjectById(projectId);
		
		return new ResponseEntity<>(projects,HttpStatus.OK);
		
	}
	

	@PostMapping
	public ResponseEntity<Project> createById (
			  @RequestHeader("Authorization") String jwt,
			@RequestBody Project project) throws Exception{
		
		User user = userservice.findUserProfileByJwt(jwt);
		Project projects = projectService.createProject(project,user);
		
		return new ResponseEntity<>(projects,HttpStatus.OK);
		
	}
	@PutMapping("/{projectId}")
	public ResponseEntity<Project> updateProject(
	        @PathVariable Long projectId,
	        @RequestHeader("Authorization") String jwt,
	        @RequestBody Project project
	) throws Exception {
	    User user = userservice.findUserProfileByJwt(jwt);
	    Project updatedproject = projectService.updateProject(project, projectId);
	    return new ResponseEntity<>(updatedproject, HttpStatus.OK);
	}

	@DeleteMapping("/{projectId}")
	public ResponseEntity<MessageResponce> deleteProject(
	        @PathVariable Long projectId,
	        @RequestHeader("Authorization") String jwt
	      
	) throws Exception {
	    User user = userservice.findUserProfileByJwt(jwt);
	  projectService.deleteProject( projectId,user.getId());
	    MessageResponce messageResponce = new MessageResponce("Project Deleted successfully");
	    return new ResponseEntity<>(messageResponce, HttpStatus.OK);
	}
	
	@GetMapping("/search")
	public ResponseEntity<List<Project>> searchProjects(
	        @RequestParam(required = false) String keyword,

	        @RequestHeader("Authorization") String jwt
	) throws Exception {
	    User user = userservice.findUserProfileByJwt(jwt);
	    List<Project> projects = projectService.searchProjects(keyword, user);
	    return new ResponseEntity<>(projects, HttpStatus.OK);
	}
	
	@GetMapping("/{projectId}/chat")
	public ResponseEntity<Chat> getChatByProjectId(
	        @PathVariable Long projectId,
	        @RequestHeader("Authorization") String jwt
	) throws Exception {
	    User user = userservice.findUserProfileByJwt(jwt);
	    Chat chat = projectService.getChatByProjectId(projectId);
	    return new ResponseEntity<>(chat, HttpStatus.OK);
	}
	
	@PostMapping("/invite")
	public ResponseEntity<MessageResponce> inviteProject(
             @RequestBody InviteRequest inviteRequest,
	        @RequestHeader("Authorization") String jwt
	     
	) throws Exception {

	        User user = userservice.findUserProfileByJwt(jwt);
	        invitationService.sendInvitation(inviteRequest.getEmail(), inviteRequest.getProjectId());
	        MessageResponce messageResponce = new MessageResponce("User invitation send ");
	        return new ResponseEntity<>(messageResponce , HttpStatus.OK);
	}


	@GetMapping("/accept_invitation")
	public ResponseEntity<Invitation> acceptProject(
           @RequestParam String token,
	        @RequestHeader("Authorization") String jwt
	     
	) throws Exception {

	        User user = userservice.findUserProfileByJwt(jwt);
	      Invitation invitation =   invitationService.acceptInvitation(token, user.getId());
	      projectService.addUserToProject(invitation.getProjectId(),user.getId());
	        MessageResponce messageResponce = new MessageResponce("User invitation send ");
	        return new ResponseEntity<>(invitation , HttpStatus.ACCEPTED);
	}

	
}
