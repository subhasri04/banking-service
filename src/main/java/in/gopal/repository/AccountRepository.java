package in.gopal.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import in.gopal.model.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {
	
    Optional<Account> findById(Long id);
}
