package com.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
	@GetMapping("/aws/test")
	public String testApp() {
		return "AWS running...";
	}
	@GetMapping("/aws/test")
	public String testCICDPipline() {
		return "CICD deployeement working....";
	}
}
