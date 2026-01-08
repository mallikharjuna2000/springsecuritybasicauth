package com.codegnan.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BankRestController {
	@GetMapping("/balance")
	public String balanace() {
		return "Your account balance is 7000.89 INR";
	}

	@GetMapping("/transfer")
	public String atmTransfer() {
		return "Your amount tranfer succesfully";
	}

	@GetMapping("/login-check")
	public String login() {
		return "Your Login success";
	}

	@GetMapping("/contact")
	public String getContactInfo() {
		return "Contact Us ::abc@bank.com";
	}
}
