package in.gopal.service;

import in.gopal.dto.CredentialDto;
import in.gopal.dto.LoginRequestDto;
import in.gopal.dto.LoginResponseDto;

public interface CredentialService {
	
	CredentialDto findByUsername(String username);
	
	CredentialDto save(CredentialDto credentialDto);
	
	LoginResponseDto login(LoginRequestDto loginRequestDto);
	
	void deleteById(Integer id);

}
