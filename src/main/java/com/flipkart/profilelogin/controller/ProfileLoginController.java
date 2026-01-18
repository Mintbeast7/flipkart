package com.flipkart.profilelogin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.flipkart.profilelogin.pojo.UserPojo;
import com.flipkart.profilelogin.service.UserService;

@Controller
public class ProfileLoginController {
    
	@Autowired
	UserService userService;
	
    @GetMapping("viewProfile")
	public String viewProfilePage() {
	System.out.println("ProfileLoginController.viewProfilePage()::::::");   	
		return "loginpage";
	}
    
    @PostMapping("createprofile")
    public String createProfile(@ModelAttribute UserPojo userPojo) {
    	System.out.println("ProfileLoginController.createProfile()");
    	Integer rowEffect = userService.passProfile(userPojo);
    	System.out.println("Data Insert: " + rowEffect);
		return "loginconfirmation";   	
    }
	
}
