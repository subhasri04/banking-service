package in.gopal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.gopal.model.Account;
import in.gopal.model.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
	
	List<Transaction> findByAccountId(Long accountId);

}
