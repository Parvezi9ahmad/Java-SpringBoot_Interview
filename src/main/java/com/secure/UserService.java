package com.secure;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service // 2
public class UserService implements UserDetailsService {

	@Autowired
	private UserRepository userRepository;

	public UserEntity getUserFromUserName(String username) {

		UserEntity userEntity = userRepository.findByUsernameAndIsActive(username, true)
				.orElseThrow(() -> new UsernameNotFoundException("User is not available"));
		return userEntity;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		UserEntity user = getUserFromUserName(username);

		UserDetails userDetails = User.builder().username(user.getUsername()).password(user.getPassword())
				.authorities(Collections.EMPTY_LIST).build();
		return userDetails;
	}
}
