package com.app.controller;

import java.util.Date;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class MyController 
{
	@RequestMapping("/home")
	public String show()
	{
		return"welcome to springboot jsp";
	}

	@RequestMapping("show")
	public String welcome(Model m) {
		m.addAttribute("msg", "Welcome App:" + new Date());
	{
		return  "Home";
	}
}
}
