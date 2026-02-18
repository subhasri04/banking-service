package in.gopal.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import in.gopal.model.RoleBasedAuthority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter

public class CredentialDto {
	
	private Integer credentialId;
	
	@NotBlank(message = "Username is mandatory")
	private String username;
	
	@Size(min = 6, message = "Password must be at least 6 characters")
	private String password;
	private RoleBasedAuthority roleBasedAuthority;
	private Boolean isEnabled;
	private Boolean isAccountNonLocked;
	private Boolean isAccountNonExpired;
	private Boolean isCredentialsNonExpired;
	
	@JsonProperty("user")
	private UserDto userDto;
	
}
