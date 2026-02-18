package in.gopal.helper;
import in.gopal.dto.CredentialDto;
import in.gopal.model.Credential;

public interface CredentialMappingHelper {
	
    // DTO -> Entity
    public static Credential map(CredentialDto credentialDto) {
        if (credentialDto == null) {
            return null;
        }
        Credential credential = new Credential();
        credential.setCredentialId(credentialDto.getCredentialId());
        credential.setUsername(credentialDto.getUsername());
        credential.setRoleBasedAuthority(credentialDto.getRoleBasedAuthority());
        credential.setIsEnabled(credentialDto.getIsEnabled());
        credential.setIsAccountNonLocked(credentialDto.getIsAccountNonLocked());
        credential.setIsAccountNonExpired(credentialDto.getIsAccountNonExpired());
        credential.setIsCredentialsNonExpired(credentialDto.getIsCredentialsNonExpired());
        
        return credential;
    }
	
 // Entity -> DTO
	public static CredentialDto map(Credential credential) {
		
		if(credential == null) {
			return null;
		}
		
		CredentialDto credentialDto = new CredentialDto();
		
		credentialDto.setCredentialId(credential.getCredentialId());
		credentialDto.setUsername(credential.getUsername());
        credentialDto.setRoleBasedAuthority(credential.getRoleBasedAuthority());
        credentialDto.setIsEnabled(credential.getIsEnabled());
        credentialDto.setIsAccountNonLocked(credential.getIsAccountNonLocked());
        credentialDto.setIsAccountNonExpired(credential.getIsAccountNonExpired());
        credentialDto.setIsCredentialsNonExpired(credential.getIsCredentialsNonExpired());
        
		return credentialDto;
	}

}
