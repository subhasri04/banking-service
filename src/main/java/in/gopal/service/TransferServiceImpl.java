package in.gopal.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import in.gopal.model.Account;
import in.gopal.model.Transaction;
import in.gopal.model.TransactionType;
import in.gopal.model.User;
import in.gopal.repository.AccountRepository;
import in.gopal.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service	
@RequiredArgsConstructor
public class TransferServiceImpl implements TransferService {

	    private final AccountRepository accountRepository;
	    private final TransactionRepository transactionRepository;
	    private final UserService userService;
   @Override
   public void transfer(TransferRequestDto transactionDto) {
		
		if(transactionDto.getFromAccountId().equals(transactionDto.getToAccountId())) {
			
			throw new IllegalArgumentException("Cannot transfer to the same account");
		}
		
		User loggedInUser = userService.getLoggedInUser();
		
		Account fromAccount = accountRepository.findById(transactionDto.getFromAccountId())
								.filter(Account :: getIsActive)
								.filter(acc -> acc.getUser().getUserId().equals(loggedInUser.getUserId()))
				                .orElseThrow(() -> new IllegalArgumentException("From Account not found"));
		
	    Account toAccount = accountRepository.findById(transactionDto.getToAccountId())
	                             .filter(Account :: getIsActive)
	                             .orElseThrow(() -> new RuntimeException("Invalid destination account"));
	    
	    if(fromAccount.getBalance() < transactionDto.getAmount()) {
	    	
	    	//throw new IllegalArgumentException("Insufficient balance in the source account");
	    	throw new RuntimeException("Insufficient balance");
	    }
	    
	 // 💰 Balance updates
	    
	    fromAccount.setBalance(fromAccount.getBalance() - transactionDto.getAmount());
	    toAccount.setBalance(toAccount.getBalance() + transactionDto.getAmount());
	    
	    accountRepository.save(fromAccount);
	    accountRepository.save(toAccount);
	    
	    // 📜 Transaction records
	    Transaction debitTxn  = Transaction.builder()
	            .amount(transactionDto.getAmount())
	            .type(TransactionType.TRANSFER_OUT)
	            .timestamp(LocalDateTime.now())
	            .account(fromAccount)
	            .build();

	    Transaction creditTxn  = Transaction.builder()
	            .amount(transactionDto.getAmount())
	            .type(TransactionType.TRANSFER_IN)
	            .timestamp(LocalDateTime.now())
	            .account(toAccount)
	            .build();

	    transactionRepository.save(debitTxn);
	    transactionRepository.save(creditTxn);
	    
	    
	    log.info("Transfer of amount {} from account {} to account {} completed successfully.",
	            transactionDto.getAmount(), fromAccount.getId(), toAccount.getId());	
		
	}

}
