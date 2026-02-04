package com.examples.ObjectMappers;

import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

	@Autowired
	private UserRepository repo;

	@Autowired
	private contactRepository contactRepo;

	private UserMapper usermapper = Mappers.getMapper(UserMapper.class);

	public UserResponse getUserByID(long id) {
		User user = repo.findById(id).orElseThrow(() -> new RuntimeException("User is not found"));

		Contact contact = contactRepo.findById(id).orElseThrow(() -> new RuntimeException("Conatc "));

		UserResponse userresponse = usermapper.mapToUserAndContactToUserResponse(user, contact);
		return userresponse;
	}
	
	public UserResponse postUser(UserResponse response) {
		User user = usermapper.mapUserResponseToUser(response);
		User save = repo.save(user);
		usermapper.mapUserToUserresponse(save);
		return response;
		
	}

}
