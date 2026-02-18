package in.gopal.service;

import java.util.List;

import in.gopal.dto.AddressDto;
import in.gopal.model.Address;

public interface AddressService {
	
	//AddressDto save(AddressDto addressDto);
	//AddressDto findById(Integer addressId);
    AddressDto createAddress(AddressDto addressDto, String username);

    List<AddressDto> getMyAddresses();

    AddressDto updateAddress(Integer addressId, AddressDto addressDto);

    void deleteAddress(Integer addressId);
    
	List<Address> getUserAddress();

}
