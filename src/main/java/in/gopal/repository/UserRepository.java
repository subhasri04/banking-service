package in.gopal.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import in.gopal.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
	
	//fetch user details by username
	//input : username
	//output : User object
	
	Optional<User> findByCredentialUsername(String username);	

}
