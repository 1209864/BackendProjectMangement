//package com.main.service;
//
//import java.util.UUID;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.main.model.Invitation;
//
//import jakarta.mail.MessagingException;
//
//@Service
//public class InvitationServiceImple implements InvitationService{
//
//	@Autowired
//	private InvitationRepo invitationRepo;
//	
//	@Autowired
//	EmailService emailService;
//	@Override
//	public void sendInvitation(String email, long projectId) throws MessagingException {
//		
//	String invitationToken =  UUID.randomUUID().toString();
//	
//	Invitation invitation = new Invitation();
//	invitation.setEmail(email);
//	invitation.setProjectId(projectId);
//	invitation.setToken(invitationToken);
//	
//	invitationRepo.save(invitation);
//	
//	String invitationLink = "http://localhost:5173/accept_invitation?token=" + invitationToken;
//	emailService.sendEmailWithToken(email, invitationLink);
//
//	}
//
//	@Override
//	public Invitation acceptInvitation(String token, long userId) throws Exception {
//		Invitation invitation = invitationRepo.findByToken(token);
//		if (invitation == null) {
//			throw new Exception("Invalid Invitation Token");
//		}
//		return invitation;
//	}
//
//	@Override
//	public String getTokenByUserMail(String userEmail) {
//	    
//		Invitation invitation = invitationRepo.findByEmail(userEmail);
//		
//		return invitation.getToken();
//	}
//
//	@Override
//	public void deleteToken(String token) {
//	Invitation invitation = invitationRepo.findByToken(token);
//	invitationRepo.delete(invitation);
//		
//	}
//
//}

package com.main.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.main.model.Invitation;

import jakarta.mail.MessagingException;

@Service
public class InvitationServiceImple implements InvitationService {

    @Autowired
    private InvitationRepo invitationRepo;

    @Autowired
    private EmailService emailService;

    // ✅ FRONTEND URL FROM CONFIG
    @Value("${app.frontend.url}")
    private String frontendUrl;

    @Override
    public void sendInvitation(String email, long projectId) throws MessagingException {

        String invitationToken = UUID.randomUUID().toString();

        Invitation invitation = new Invitation();
        invitation.setEmail(email);
        invitation.setProjectId(projectId);
        invitation.setToken(invitationToken);

        invitationRepo.save(invitation);

        // ✅ FIXED LINK (NO LOCALHOST)
        String invitationLink = frontendUrl + "/accept_invitation?token=" + invitationToken;

        emailService.sendEmailWithToken(email, invitationLink);
    }

    @Override
    public Invitation acceptInvitation(String token, long userId) throws Exception {
        Invitation invitation = invitationRepo.findByToken(token);

        if (invitation == null) {
            throw new Exception("Invalid Invitation Token");
        }

        return invitation;
    }

    @Override
    public String getTokenByUserMail(String userEmail) {
        Invitation invitation = invitationRepo.findByEmail(userEmail);
        return invitation.getToken();
    }

    @Override
    public void deleteToken(String token) {
        Invitation invitation = invitationRepo.findByToken(token);
        invitationRepo.delete(invitation);
    }
}
