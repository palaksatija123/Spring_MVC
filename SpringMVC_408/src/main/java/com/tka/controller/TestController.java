package com.tka.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class TestController {

	@RequestMapping("/")
	public String name() {
		return "login";
		
	}
	
	@RequestMapping("/login-user")
	public String loginUser(@RequestParam String username,@RequestParam String password) {
		System.out.println(username);
		System.out.println(password);
		return "login";
		
	}
}
