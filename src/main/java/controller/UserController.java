package controller;
import model.Users;
import service.UserService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller

public class UserController {
	private final UserService userService;
	public UserController(UserService userService) {
	this.userService = userService;
	}
	
	@GetMapping("/signup")
	public String showSignupForm(Model model) {
	model.addAttribute("user", new Users());
	return "signup";
	}
	
	@PostMapping("/signup")
	public String signup(@ModelAttribute Users user, Model model) {
	String result = userService.registerUser(user);
	model.addAttribute("message", result);
	return "signup";
	}
	
	@GetMapping("/login")
	public String showLoginForm() {
	return "login";
	}
	
	@PostMapping("/login")
	public String login(@RequestParam String email, @RequestParam String password, Model
	model) {
	boolean success = userService.authenticate(email, password);
	model.addAttribute("message", success ? "Login successful" : "Invalid creden􀆟als");
	return "login";
	}
	}


