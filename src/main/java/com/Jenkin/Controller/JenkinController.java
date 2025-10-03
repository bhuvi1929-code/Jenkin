package com.Jenkin.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class JenkinController {
	@GetMapping(value = "/getnew")
	public String gethello() {
		return "Hello Jenkin"; 
	}

} 
