package com.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
	@GetMapping("/aws/test")
	public String testApp() {
		return "AWS running...";
	}
	@GetMapping("/aws/cicd")
	public String testCICDPipline() {
		return "CICD deployeement working....";
	}
	@GetMapping("/test")
	public String test() {
	    return "Hello CI/CD Version 2";
	}
	@GetMapping("/test/3")
	public String test3() {
	    return "Hello CI/CD Version 3";
	}
}
