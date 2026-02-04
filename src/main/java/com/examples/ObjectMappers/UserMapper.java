package com.examples.ObjectMappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface UserMapper {

	// @BeanMapping(ignoreByDefault = true)
	@Mapping(source = "username", target = "name")
	@Mapping(source = "dateOfBirth", target = "dob")
	@Mapping(target = "password", ignore = true)
	@Mapping(source = "status", target = "status", defaultValue = "INACTIVE")
	UserResponse mapUserToUserresponse(User user);

	@Mapping(source = "user.username", target = "name")
	@Mapping(source = "user.dateOfBirth", target = "dob")
	@Mapping(source = "user.status", target = "status", defaultValue = "INACTIVE")
	@Mapping(target = "user.password", ignore = true)
	@Mapping(source = "contact.mobileNumber", target = "mob", qualifiedByName = "masknums")
	@Mapping(source = "contact.email_id", target = "email")
	UserResponse mapToUserAndContactToUserResponse(User user, Contact contact);

	@Named("masknums")
	static String getPhone(String phone) {
		return "******" + phone.substring(6);
	}

	@Mapping(source = "name", target = "username")
	@Mapping(source = "dob", target = "dateOfBirth")
	User mapUserResponseToUser(UserResponse response);

}
