//package com.main.service;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.mail.MailSendException;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.mail.javamail.MimeMessageHelper;
//import org.springframework.stereotype.Service;
//
//import jakarta.mail.MessagingException;
//import jakarta.mail.internet.MimeMessage;
//
//
//@Service
//public class EmailServiceImpl implements EmailService {
//
//	@Autowired
//	private JavaMailSender javaMailSender;
//	
//	@Override
//	public void sendEmailWithToken(String userEmail, String link) throws MessagingException {
//		
//		MimeMessage message = javaMailSender.createMimeMessage();
//		MimeMessageHelper helper = new MimeMessageHelper(message,"utf-8");
//		
//        String subject="Join The Project Invitation";
//		String text="Click the link to join the project team: "+link;
//				
//		helper.setSubject(subject);
//		helper.setText(text,true);
//		helper.setTo(userEmail);
//		
//		try {
//			javaMailSender.send(message);
//		} catch (Exception e) {
//			throw new MailSendException("Failed to send the email");
//		}
//	}
//
//}
package com.main.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailSendException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender javaMailSender;

    @Override
    public void sendEmailWithToken(String userEmail, String link) throws MessagingException {

        MimeMessage message = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, "utf-8");

        String subject = "Join The Project Invitation";

        // ✅ PROFESSIONAL HTML EMAIL
        String text = "<div style='font-family:Arial,sans-serif;'>"
                + "<h2>Project Invitation</h2>"
                + "<p>You have been invited to join a project.</p>"
                + "<p>Click the button below to join:</p>"
                + "<a href='" + link + "' "
                + "style='display:inline-block;padding:10px 20px;"
                + "background-color:#4CAF50;color:white;"
                + "text-decoration:none;border-radius:5px;'>"
                + "Join Project</a>"
                + "<br><br>"
                + "<p>If the button doesn't work, use this link:</p>"
                + "<p>" + link + "</p>"
                + "</div>";

        helper.setSubject(subject);
        helper.setText(text, true);
        helper.setTo(userEmail);

        // ✅ IMPORTANT (SENDER EMAIL)
        helper.setFrom("vaibhavwalunjkar35@gmail.com");

        try {
            javaMailSender.send(message);
        } catch (Exception e) {
            e.printStackTrace(); // show real error
            throw new MailSendException("Failed to send the email");
        }
    }
}