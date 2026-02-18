package in.gopal.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponseDto {
	
	//private Integer userId;
	private String token;
	private String username;
	private String role;
	//private String message;

}
