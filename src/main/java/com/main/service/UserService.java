package com.main.service;

import com.main.model.User;

public interface UserService {

	User findUserProfileByJwt(String Jwt) throws Exception;
	
	User findUserByEmail(String Email) throws Exception;
	
	User findUserById(Long Id) throws Exception;
	
	User updateUsersProjectSize(User user, int number) throws Exception;
}
