package in.gopal.service;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import in.gopal.dto.CredentialDto;
import in.gopal.dto.LoginRequestDto;
import in.gopal.dto.LoginResponseDto;
import in.gopal.exception.CredentialNotFoundException;
import in.gopal.helper.CredentialMappingHelper;
import in.gopal.model.Credential;
import in.gopal.repository.CredentialRepository;
import in.gopal.security.JwtUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional

public class CredentialServiceImpl implements CredentialService {
	private final CredentialRepository credentialRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtUtil jwtUtil;
	
	
	@Override
	public CredentialDto findByUsername(String username) {
		
		Credential credential = credentialRepository.findByUsername(username)
				.orElseThrow(()-> new CredentialNotFoundException("Credential not found with username: " + username));
		
		return CredentialMappingHelper.map(credential);

	}
	
	@Override
	public CredentialDto save(CredentialDto credentialDto) {
		
		if (credentialRepository.existsByUsername(credentialDto.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
		Credential credential = new Credential();
		
		credential.setUsername(credentialDto.getUsername());
		
		// Encode the password before saving --> Encrypt the password
		credential.setPassword(passwordEncoder.encode(credentialDto.getPassword()));
		
		credential.setRoleBasedAuthority(credentialDto.getRoleBasedAuthority());
		credential.setIsEnabled(Boolean.TRUE);
		credential.setIsAccountNonLocked(Boolean.TRUE);
        credential.setIsAccountNonExpired(Boolean.TRUE);
        credential.setIsCredentialsNonExpired(Boolean.TRUE);
		
		Credential result = credentialRepository.save(credential);
		return CredentialMappingHelper.map(result);
	}

	@Override
	public void deleteById(Integer id) {
		credentialRepository.deleteById(id);
		
	}

	 @Override
	public LoginResponseDto login(LoginRequestDto loginRequestDto) {
		
		Credential credential = credentialRepository
				.findByUsername(loginRequestDto.getUsername())
				.orElseThrow(()-> new RuntimeException("Invalid username or password"));
		
		// Check if the password matches
		//boolean isPasswordMatch = passwordEncoder.matches(loginRequestDto.getPassword(), credential.getPassword())
		 // ✅ PASSWORD MATCH
        if (!passwordEncoder.matches(
                loginRequestDto.getPassword(),
                credential.getPassword())) {
            throw new RuntimeException("Invalid username or password");
        }
		
		//Account status check
		
		if (!credential.getIsEnabled()
				|| !credential.getIsAccountNonLocked() 
				|| !credential.getIsAccountNonExpired() 
				|| !credential.getIsCredentialsNonExpired()) {
			throw new RuntimeException("Account is not in a valid state for login");
		}
		
		String token = jwtUtil.generateToken(credential.getUsername());
		
		return LoginResponseDto.builder()
					.token(token)
					.username(credential.getUsername())
					.role(credential.getRoleBasedAuthority().name())
					.build();
		
	} 

}
