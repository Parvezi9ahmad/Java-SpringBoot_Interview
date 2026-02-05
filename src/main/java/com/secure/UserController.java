package com.secure;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private PasswordEncoder encoder;

	@GetMapping("/encodedPass")
	public void svaeAuthenticationUser(@RequestParam String username,@RequestParam String password) {
		UserEntity user=new UserEntity();
		user.setUsername(username);
		user.setPassword(encoder.encode(password));
		user.setIsActive(true);
		
		userRepo.save(user);
	}
}
