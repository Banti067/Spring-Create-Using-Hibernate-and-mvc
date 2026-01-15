package com.solace.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.solace.entity.UserEntity;
import com.solace.model.UserModel;
import com.solace.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	UserRepository userRepository;

	public int userRegister(UserModel userModel) {
		
		System.out.println("UserService.userRegister().........." + userModel.getMobileNumber());
		
		UserEntity entity = new UserEntity();
		
		entity.setName(userModel.getName());
		entity.setEmail(userModel.getEmail());
		entity.setMobileNumber(userModel.getMobileNumber());
		
		Integer reponse = userRepository.saveUser(entity);
        System.out.println("UserService.userRegister()..............." + reponse.intValue());		
		return reponse;
	}
}
