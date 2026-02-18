package in.gopal.service;

import java.util.List;

import in.gopal.dto.UserDto;
import in.gopal.model.User;

public interface UserService {

	UserDto saveUser(UserDto userDto);
	UserDto findById(String userId);
	List<UserDto> findAllUsers();
	UserDto updateUser(String userId, UserDto userDto);
	void deleteById(String userId);
	UserDto findByUsername(String username);
	
	 User getLoggedInUser();
	
}
