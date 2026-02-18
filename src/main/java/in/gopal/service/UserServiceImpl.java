package in.gopal.service;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import in.gopal.repository.CredentialRepository;
import in.gopal.repository.UserRepository;
import in.gopal.security.SecurityConfig;
import in.gopal.security.SecurityUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import in.gopal.dto.CredentialDto;
import in.gopal.dto.UserDto;
import in.gopal.exception.UserNotFoundException;
import in.gopal.helper.CredentialMappingHelper;
import in.gopal.helper.UserMappingHelper;
import in.gopal.model.Credential;
import in.gopal.model.User;

@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

	private final PasswordEncoder passwordEncoder;
	private final UserRepository userRepository;
	private final CredentialRepository credentialRepository;
	private final SecurityUtil securityUtil;

	// imput userDto -> User
	// User -> UserDto
	public static final org.slf4j.Logger log =
	        org.slf4j.LoggerFactory.getLogger(UserServiceImpl.class);

	
	
	@Override
	public UserDto saveUser(UserDto userDto) {	
		
		
			if(userDto.getCredentialDto() == null) {
				throw new RuntimeException("Credential details are required");
			}
			
			if(credentialRepository.existsByUsername(
					userDto.getCredentialDto().getUsername())) {
				throw new RuntimeException("Username already exists");
			}
			
			User user = UserMappingHelper.map(userDto);
			Credential credential = CredentialMappingHelper.map(userDto.getCredentialDto());
			
			credential.setPassword(passwordEncoder.encode(userDto.getCredentialDto().getPassword()));
			credential.setUser(user);
			user.setCredential(credential);
			
			User dbUser = userRepository.save(user);
			UserDto result = UserMappingHelper.map(dbUser);
			
			return result;
	}
	

	@Override
	public UserDto findById(String userId) {

		User user = userRepository.findById(Long.parseLong(userId))
				.orElseThrow(()-> new UserNotFoundException("User not found with id: " + userId));
						
		return UserMappingHelper.map(user);
	}

	@Override
	public List<UserDto> findAllUsers() {
		return userRepository.findAll()
				.stream()
				.map(UserMappingHelper::map)
				.collect (Collectors.toList());
	}

	@Override
	public UserDto updateUser(String userId, UserDto userDto) {
		// Fetch existing user
		User user = userRepository.findById(Long.parseLong(userId))
				.orElseThrow(()-> new RuntimeException("User not found with id: " + userId));
		
		// Update user details
		user.setFirstName(userDto.getFirstName());
		user.setLastName(userDto.getLastName());
		user.setEmail(userDto.getEmail());
		user.setPhoneNumber(userDto.getPhoneNumber());
		
		// Update credential if provided
		if (userDto.getCredentialDto() != null) {
			
			Credential credential = user.getCredential();
			if (credential == null) {
				credential = new Credential();
			}
			
			CredentialDto credentialDto = userDto.getCredentialDto();
			
			credential.setUsername(credentialDto.getUsername());
			credential.setPassword(passwordEncoder.encode(credentialDto.getPassword()));
			credential.setRoleBasedAuthority(credentialDto.getRoleBasedAuthority());
			credential.setIsEnabled(credentialDto.getIsEnabled());
			credential.setIsAccountNonLocked(credentialDto.getIsAccountNonLocked());
			credential.setIsAccountNonExpired(credentialDto.getIsAccountNonExpired());
			credential.setIsCredentialsNonExpired(credentialDto.getIsCredentialsNonExpired());
			
			// VERY IMPORTANT (fixes null issue)
			
			credential.setUser(user);
			user.setCredential(credential);	
		}
		
		
		// Save updated user
		User updatedUser = userRepository.save(user);
		
		// Convert entity to UserDto and return
		return UserMappingHelper.map(updatedUser);
	}

	@Override
	public void deleteById(String userId) {
		
		//Integer id = Integer.parseInt(userId);
		
		User user = userRepository.findById(Long.parseLong(userId))
				.orElseThrow(()-> new RuntimeException("User not found with id: " + userId));
		
		//Handle credential deletion if needed
	/*	if (user.getCredential() != null) {
			Credential credential = user.getCredential();
			
			credential.setUser(null);
			user.setCredential(null);
		}
		
		//Handle address deletion if needed
		if (user.getAddresses() != null) {
			
			Set<Address> address = user.getAddresses();
			
			for (Address addr : address) {
				addr.setUser(null);
			}
			user.getAddresses().clear();
		} */
		
		userRepository.delete(user);
	}

	
	@Override
	public UserDto findByUsername(String username) {
		
		Credential credential = credentialRepository.findByUsername(username)
				.orElseThrow(() -> new RuntimeException("Credential not found with username: " + username));
		
		User user = credential.getUser();
		
		if (user == null) {
			throw new RuntimeException("User not found for username: " + username);
		}
		
		return UserMappingHelper.map(user);
	}


	@Override
	public User getLoggedInUser() {
		String username = securityUtil.getCurrentUsername();
		
		return userRepository.findByCredentialUsername(username)
				.orElseThrow(() -> new RuntimeException("Logged in user not found"));
	}

}
