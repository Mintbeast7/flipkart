package com.flipkart.profilelogin.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flipkart.profilelogin.entity.UserEntity;
import com.flipkart.profilelogin.pojo.UserPojo;
import com.flipkart.profilelogin.repository.UserDao;

@Service
public class UserService {
    
	@Autowired
	UserDao userDao;
	
	public int passProfile(UserPojo userPojo) {
		
		UserEntity userEntity = new UserEntity();
		
		userEntity.setEmail(userPojo.getEmail());
		
		userEntity.setPassword(userPojo.getPassword());
				
		return userDao.saveProfile(userEntity);
		
	}
}
