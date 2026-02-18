package in.gopal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.gopal.dto.CredentialDto;
import in.gopal.dto.LoginRequestDto;
import in.gopal.dto.LoginResponseDto;
import in.gopal.service.CredentialService;
import in.gopal.service.CredentialServiceImpl;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/credentials")
public class CredentialController {
	
	//@Autowired
	//private CredentialServiceImpl credentialServiceImpl;
	
	@Autowired
	private CredentialService credentialService;
	
	@GetMapping("username/{uname}")
	public ResponseEntity<CredentialDto> findByUsername(@PathVariable("uname") String username) {
		CredentialDto result = credentialService.findByUsername(username);
		return ResponseEntity.ok(result);
	}
	
	@PostMapping
	public ResponseEntity<CredentialDto> save(@Valid @RequestBody CredentialDto credentialDto) {
		CredentialDto result = credentialService.save(credentialDto);
		return ResponseEntity.ok(result);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<Void> deleteById(@PathVariable Integer id) {
		credentialService.deleteById(id);
		return ResponseEntity.noContent().build();
	}
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto) {
		
		LoginResponseDto responseDto = credentialService.login(loginRequestDto);
		return ResponseEntity.ok(responseDto);
	}

}
