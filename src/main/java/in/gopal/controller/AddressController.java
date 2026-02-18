package in.gopal.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.gopal.dto.AddressDto;
import in.gopal.service.AddressService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/address")
@Slf4j
@RequiredArgsConstructor
public class AddressController {
	
	
	private final AddressService addressService;
	
	@PostMapping
    public ResponseEntity<AddressDto> createAddress(
            @RequestBody AddressDto addressDto, Authentication authentication) {

		String username = authentication.getName();
		AddressDto save = addressService.createAddress(addressDto, username);
        return ResponseEntity.ok(save);
    }

    @GetMapping
    public ResponseEntity<List<AddressDto>> getMyAddresses() {
        return ResponseEntity.ok(addressService.getMyAddresses());
    }

    @PutMapping("/{id}")
    public ResponseEntity<AddressDto> updateAddress(
            @PathVariable Integer id,
            @RequestBody AddressDto addressDto) {

        return ResponseEntity.ok(
                addressService.updateAddress(id, addressDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAddress(
            @PathVariable Integer id) {

        addressService.deleteAddress(id);
        return ResponseEntity.ok("Address deleted successfully");
    }
}
