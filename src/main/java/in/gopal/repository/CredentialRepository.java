package in.gopal.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import in.gopal.model.Credential;

public interface CredentialRepository extends JpaRepository<Credential, Integer> {

	Optional<Credential> findByUsername(String username);

	boolean existsByUsername(String username);
}
