package com.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.main.config.JwtProvider;
import com.main.model.User;
import com.main.repo.UserRepo;
import com.main.request.Loginrequest;
import com.main.responce.authResponce;
import com.main.service.CostomerUserDetailsImpl;
import com.main.service.SubscriptionService;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	PasswordEncoder encoder;
	
	@Autowired
	SubscriptionService  subscriptionService;
	
	@Autowired
	private CostomerUserDetailsImpl costomerUserDetailsImpl;
	
	@PostMapping("/signup")
public ResponseEntity<authResponce> createUserHandler(@RequestBody User user) throws Exception {

    User isUserExist = userRepo.findByEmail(user.getEmail());

    if (isUserExist != null) {
        throw new Exception("email already exist with another account");
    }

    User createdUser = new User();
    createdUser.setPassword(encoder.encode(user.getPassword()));
    createdUser.setEmail(user.getEmail());
    createdUser.setFullName(user.getFullName());

    User savedUser = userRepo.save(createdUser);

    subscriptionService.crearteSubscription(savedUser);

    Authentication authentication = new UsernamePasswordAuthenticationToken(
            user.getEmail(),
            user.getPassword()
    );

    SecurityContextHolder.getContext().setAuthentication(authentication);

    String jwt = JwtProvider.generateToken(authentication);

    authResponce re = new authResponce();
    re.setJwt(jwt);
    re.setMessage("signup success");

    return new ResponseEntity<>(re, HttpStatus.CREATED);
}
	@PostMapping("/signin")
	public ResponseEntity<authResponce> signing(@RequestBody Loginrequest loginrequest ){
		
		String username = loginrequest.getEmail();
		String password = loginrequest.getPassword();
		
		    Authentication authentication = autheticate(username,password);
		    SecurityContextHolder.getContext().setAuthentication(authentication);
		    String jwt = JwtProvider.generateToken(authentication);
		    
		    authResponce re = new authResponce();
		    re.setJwt(jwt);
		    re.setMessage("signin success");
		    
		    return new ResponseEntity<>(re, HttpStatus.CREATED);
	}
	private Authentication autheticate(String username, String password) {
	
	UserDetails details = 	costomerUserDetailsImpl.loadUserByUsername(username);
	if (details== null) {
		throw new BadCredentialsException("invalid username");
	}
	if (!encoder.matches(password, details.getPassword())) {
		throw new BadCredentialsException("invalid username");
	}
		return new UsernamePasswordAuthenticationToken(details,null,details.getAuthorities());
	}

}
