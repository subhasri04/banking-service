package in.gopal.helper;
import in.gopal.dto.CredentialDto;
import in.gopal.dto.UserDto;
import in.gopal.model.Credential;
import in.gopal.model.User;

public interface UserMappingHelper {

	
	public static User map(UserDto userDto) {
		
		if(userDto == null) {
			return null;
		}
		
		//DTO → ENTITY

		User user = new User();
		
		user.setUserId(userDto.getUserId());
		user.setFirstName(userDto.getFirstName());
		user.setLastName(userDto.getLastName());
		user.setEmail(userDto.getEmail());
		user.setPhoneNumber(userDto.getPhoneNumber());

		if (userDto.getCredentialDto() == null) {
			return user;
		}

		if (userDto.getCredentialDto() != null) {

			Credential credential = new Credential();
			
			credential.setUsername(userDto.getCredentialDto().getUsername());
            credential.setRoleBasedAuthority(userDto.getCredentialDto().getRoleBasedAuthority());
            credential.setIsEnabled(userDto.getCredentialDto().getIsEnabled());
            credential.setIsAccountNonLocked(userDto.getCredentialDto().getIsAccountNonLocked());
            credential.setIsAccountNonExpired(userDto.getCredentialDto().getIsAccountNonExpired());
            credential.setIsCredentialsNonExpired(userDto.getCredentialDto().getIsCredentialsNonExpired());
            
            credential.setUser(user);
            user.setCredential(credential);
		}

		return user;
	}

	// ENTITY ->DTO
	public static UserDto map(User user) {

		if(user == null) {
			return null;
		}
		
		UserDto userDto = new UserDto();
		
		userDto.setUserId(user.getUserId());
		userDto.setFirstName(user.getFirstName());
		userDto.setLastName(user.getLastName());
		userDto.setEmail(user.getEmail());
		userDto.setPhoneNumber(user.getPhoneNumber());

		if (user.getCredential() != null) {
			CredentialDto credDto = new CredentialDto();
			
			    credDto.setUsername(user.getCredential().getUsername());
	            credDto.setRoleBasedAuthority(user.getCredential().getRoleBasedAuthority());
	            credDto.setIsEnabled(user.getCredential().getIsEnabled());
	            credDto.setIsAccountNonLocked(user.getCredential().getIsAccountNonLocked());
	            credDto.setIsAccountNonExpired(user.getCredential().getIsAccountNonExpired());
	            credDto.setIsCredentialsNonExpired(user.getCredential().getIsCredentialsNonExpired());

	            userDto.setCredentialDto(credDto);
		}

		return userDto;
	}

}
