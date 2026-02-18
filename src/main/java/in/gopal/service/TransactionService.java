package in.gopal.service;

import java.util.List;

import in.gopal.dto.TransactionDto;

public interface TransactionService {
	
	TransactionDto deposit(Long accountId, Double amount);

    TransactionDto withdraw(Long accountId, Double amount);

    List<TransactionDto> getTransactionsByAccount(Long accountId);

	boolean isAccountOwnedByUser(Long accountId, String username);

	//void transfer(TransactionDto transactionDto);

}
