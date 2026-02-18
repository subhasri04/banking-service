package in.gopal.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountDto {
	
	    private Long accountId;
	    
	    @NotBlank(message = "Account type must be select")
	    private String accountType; // SAVINGS / CURRENT
	    private Double balance;
	    private Boolean isActive;
	    
	    @JsonProperty("user")
	    private UserDto userDto;

}
