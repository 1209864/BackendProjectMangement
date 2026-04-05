package com.main.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.main.config.JwtProvider;
import com.main.model.User;
import com.main.repo.UserRepo;

@Service
public class UserServiceImplement implements UserService{

	@Autowired
 private UserRepo userrepo;
	
	
	@Override
	public User findUserProfileByJwt(String Jwt) throws Exception {
		String email = JwtProvider.getEmailFromToken(Jwt);
		return findUserByEmail(email);
	}

	@Override
	public User findUserByEmail(String Email) throws Exception {
	User user = userrepo.findByEmail(Email);
	if (user==null) {
		throw new UsernameNotFoundException("User not found ");
			}
	
	User savedUser = new User();
	savedUser.setEmail(user.getEmail());
	savedUser.setFullName(user.getFullName());
	savedUser.setId(user.getId());
	savedUser.setPassword(user.getPassword());
	savedUser.setProjectSize(user.getProjectSize());
		return savedUser;
	}

	@Override
	public User findUserById(Long Id) throws Exception {
		Optional<User> optionalUser = userrepo.findById(Id);
		if (optionalUser.isEmpty()) {
			throw new Exception("User not found");
		}
		return optionalUser.get();
	}

	@Override
	public User updateUsersProjectSize(User user, int number) throws Exception {
		user.setProjectSize(user.getProjectSize()+number);
		return userrepo.save(user);
	}

}

