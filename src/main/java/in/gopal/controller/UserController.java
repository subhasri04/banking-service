package in.gopal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.gopal.dto.UserDto;
import in.gopal.service.UserService;
import jakarta.validation.Valid;


@RestController
@RequestMapping(value="/api/users")

public class UserController {

	@Autowired
	private UserService userService;
	
	private static final org.slf4j.Logger log =
	        org.slf4j.LoggerFactory.getLogger(UserController.class);	

	
	@PostMapping
	public ResponseEntity<UserDto> save(@Valid @RequestBody UserDto userDto) {
		log.info ("UserController :: save user details ");
		UserDto dbUser = userService.saveUser(userDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(dbUser);
	}
	
	@GetMapping("{userId}")
	public  ResponseEntity<UserDto> findById(@PathVariable Integer userId) {
		log.info ("UserController :: fetch user details ");		
		return ResponseEntity.ok(userService.findById(String.valueOf(userId)));
	}
	
	@PutMapping("{userId}")
	public ResponseEntity<UserDto> updateUser(@PathVariable Integer userId, @RequestBody UserDto userDto) {
		log.info ("UserController :: update user details ");		
		UserDto updatedUser = userService.updateUser(String.valueOf(userId), userDto);
		return ResponseEntity.ok(updatedUser);
	}
	
	@DeleteMapping("{userId}")
	public ResponseEntity<Void> deleteUser(@PathVariable Integer userId) {
		log.info ("UserController :: delete user details ");		
		userService.deleteById(String.valueOf(userId));
		return ResponseEntity.noContent().build();
	}
	
	@GetMapping("/username/{username}")
	public ResponseEntity<UserDto> findByUsername(@PathVariable String username) {
		log.info ("UserController :: fetch user by username details ");		
		UserDto userDto = userService.findByUsername(username);
		return ResponseEntity.ok(userDto);
	}
	
}
