package com.solace.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.solace.model.UserModel;
import com.solace.service.UserService;

@Controller
public class UserRegisterController {
	
	@Autowired
	UserService service;

	@GetMapping("user/register")
	public String viewRegister() {
		System.out.println("UserRegisterController.viewRegister()");
		return "register-page";
	}
	
	@PostMapping("user/register-submit")
	public String createProfile(@ModelAttribute UserModel usermodel) {
		System.out.println("UserRegisterController.createProfile()...." + usermodel.getName());
		
		//Calling Service Layer
		int userID = service.userRegister(usermodel);
		System.out.println("UserRegisterController.createProfile()..." + userID);
		return "register-confirm";
	}

}
