package service;
import model.Users;
import repository.UserRepository;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.Period;

@Service

public class UserService {
	private final UserRepository userRepository;
	private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
	public UserService(UserRepository userRepository) {
	this.userRepository = userRepository;
	}
	
	public String registerUser(Users user) {
		// Age check
		int age = Period.between(user.getDob(), LocalDate.now()).getYears();
		if (age < 18) return "Age must be 18 or older";
		
		// Password rules
		String pwd = user.getPassword();
		if (pwd.length() < 10) return "Password must be at least 10 characters";
		if (pwd.chars().filter(Character::isUpperCase).count() < 2) return "Password must have atleast 2 uppercase letters";
		
		if (pwd.chars().filter(Character::isDigit).count() < 4) return "Password must have at least 4 digits";
		
		if (pwd.matches("[A-Za-z0-9]*")) return "Password must have at least 1 special symbol";
		
		if (pwd.toLowerCase().contains(user.getUsername().toLowerCase())) return "Password must not  contain username";
		
		if (user.getDob() != null && pwd.contains(user.getDob().toString())) return "Password must not contain DOB";
		
		user.setPassword(encoder.encode(user.getPassword())); // hash password
		userRepository.save(user);
		return "User registered successfully!";
		}
	
	public boolean authenticate(String email, String rawPassword) {
		return userRepository.findByEmail(email)
		.map(user -> encoder.matches(rawPassword, user.getPassword()))
		.orElse(false);
		}
		}

		
				
	


