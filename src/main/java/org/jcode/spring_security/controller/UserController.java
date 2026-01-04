
package org.jcode.spring_security.controller;

import org.jcode.spring_security.entity.ChangePassword;
import org.jcode.spring_security.entity.LoginDto;
import org.jcode.spring_security.entity.Users;
import org.jcode.spring_security.repo.UserJpaRepository;
import org.jcode.spring_security.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {


	@Autowired
	UserService service;
	
	@Autowired
	UserJpaRepository jpa;
	
	@RequestMapping("/public/api/create-user")
	public String register(@RequestBody Users user) {
		return service.createUser(user);
	}
	
	@RequestMapping("api/change-password")
	public String changePassword(@RequestBody ChangePassword password) {
		
		return service.changePassword(password);
	}
	
	@RequestMapping("api/delete-id/{email}")
	public String deleteById(@PathVariable String email) {
		
	     return service.deleteByEmail(email);
	}
	
	@RequestMapping("/public/api/login-user")
	public String SignInUser(@RequestBody LoginDto login) {
		
		return service.SignInUser(login);
	}
	
	
	@RequestMapping("/public/get-id/{email}")
	public String getById(@PathVariable String email) {
		return jpa.findById(email).toString();
	}
	
	
}
