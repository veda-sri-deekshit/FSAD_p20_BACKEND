package klu.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@CrossOrigin(origins = "*")
public class ViewController {
	@GetMapping("/")
	public String index()
	{
		return "Backend Server is Running on Port 5001!";
	}
}
