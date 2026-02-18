package in.gopal.security;

import java.util.Collections;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import in.gopal.exception.UserNotFoundException;
import in.gopal.model.Credential;
import in.gopal.repository.CredentialRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService{
	
    private final CredentialRepository credentialRepository;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UserNotFoundException {

        Credential credential = credentialRepository
                .findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "User not found with username: " + username));

        return new org.springframework.security.core.userdetails.User(
                credential.getUsername(),
                credential.getPassword(),
                credential.getIsEnabled(),
                credential.getIsAccountNonExpired(),
                credential.getIsCredentialsNonExpired(),
                credential.getIsAccountNonLocked(),
                Collections.singletonList(
                        new SimpleGrantedAuthority(
                                credential.getRoleBasedAuthority().name()
                        )
                )
        );
    }

}
