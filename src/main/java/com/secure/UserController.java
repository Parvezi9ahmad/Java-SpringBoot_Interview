package com.secure;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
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

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private JwtService jwtsvc;

	@GetMapping("/encodedPass")
	public void svaeAuthenticationUser(@RequestParam String username, @RequestParam String password,@RequestParam Role role) {
		UserEntity user = new UserEntity();
		user.setUsername(username);
		user.setPassword(encoder.encode(password));
		user.setIsActive(true);
		user.setRole(role);
		

		userRepo.save(user);
	}

	@PostMapping("/authenticate")
	public String authenticate(@RequestBody AuthRequest authRequest) {
		Authentication authenticate = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));
		if (authenticate.isAuthenticated()) {
			String role = authenticate.getAuthorities().iterator().next().getAuthority().replace("ROLE_", "");
			String generateToken = jwtsvc.generateToken(authRequest.getUsername(),role);
			return generateToken;
		}

		return null;

	}
}
