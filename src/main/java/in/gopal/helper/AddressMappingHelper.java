package in.gopal.helper;
import in.gopal.dto.AddressDto;
import in.gopal.model.Address;
import in.gopal.model.User;

public interface AddressMappingHelper {
	
	public static AddressDto map(Address address) {
		
		//ENTITY → DTO
		 if (address == null) {
	            return null;
	        }
		 
		 AddressDto dto =  new AddressDto();
		 
		    dto.setAddressId(address.getAddressId());
		    dto.setFullAddress(address.getFullAddress());
	        dto.setCity(address.getCity());
	        dto.setPostalCode(address.getPostalCode());
	       
	        // ONLY userId (not full UserDto)
	        if (address.getUser() != null) {
	            dto.setUserId(address.getUser().getUserId());
	        }
		
		return dto;
	}
	
	// DTO -> ENTITY 

	public static Address map(AddressDto addressDto) {

		if(addressDto == null) {
			return null;
		}
		
		Address address = new Address();
		//source -> target
		
		address.setAddressId(addressDto.getAddressId());
		address.setFullAddress(addressDto.getFullAddress());
		address.setCity(addressDto.getCity());
		address.setPostalCode(addressDto.getPostalCode());
		
		if(addressDto.getUserId() != null) {
			User user = new User();
			user.setUserId(addressDto.getUserId());
			address.setUser(user);
		}
		return address;
	}
}
