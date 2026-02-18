package in.gopal.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
@AllArgsConstructor
@Builder
public class AddressDto {
	
	private Integer addressId;
	private String fullAddress;
	private String city;
	private String postalCode;
	
	private Integer userId; 

}
