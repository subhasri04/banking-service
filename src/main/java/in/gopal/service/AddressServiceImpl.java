package in.gopal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import in.gopal.dto.AddressDto;
import in.gopal.helper.AddressMappingHelper;
import in.gopal.model.Address;
import in.gopal.model.User;
import in.gopal.repository.AddressRepository;
import in.gopal.repository.UserRepository;
import in.gopal.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {
	

	private final AddressRepository addressRepository;
	private final UserRepository userRepository;
	//private final JwtUtil jwtUtil;

	
	private User getLoggedInUser() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName(); //JWT Subject
        
        return userRepository.findByCredentialUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
	

	
	@Override
	public AddressDto createAddress(AddressDto addressDto, String username) {
		
		User user = userRepository.findByCredentialUsername(username)
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    Address address = Address.builder()
	            .fullAddress(addressDto.getFullAddress())
	            .city(addressDto.getCity())
	            .postalCode(addressDto.getPostalCode())
	            .user(user)  // ✅ associate logged-in user
	            .build();

	    Address saved = addressRepository.save(address);
	    return AddressMappingHelper.map(saved);
	}

	@Override
	public AddressDto updateAddress(Integer addressId, AddressDto addressDto) {
		
		User user = getLoggedInUser();
		
		Address address = addressRepository.findById(addressId)
				.orElseThrow(() -> new RuntimeException("Address not fornd"));
		if(!address.getUser().getUserId().equals(user.getUserId())) {
			throw new SecurityException("Unauthorized access");
		}
		
		address.setFullAddress(addressDto.getFullAddress());
        address.setCity(addressDto.getCity());
        address.setPostalCode(addressDto.getPostalCode());
        
		return AddressMappingHelper.map(address);
	}

	@Override
	public void deleteAddress(Integer addressId) {
		
		User user = getLoggedInUser();
		
		Address address = addressRepository.findById(addressId)
				.orElseThrow(() -> new RuntimeException("Address not found"));
		
		//Ownership check
		
		if(!address.getUser().getUserId().equals(user.getUserId())) {
			throw new SecurityException("Unauthorized access");
		}
		
		addressRepository.delete(address);
		
	}



	@Override
	public List<AddressDto> getMyAddresses() {
		// TODO Auto-generated method stub
		return null;
	}



	@Override
	public List<Address> getUserAddress() {
		// TODO Auto-generated method stub
		return null;
	}

}
