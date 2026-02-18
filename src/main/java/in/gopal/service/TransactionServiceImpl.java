package in.gopal.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import in.gopal.dto.TransactionDto;
import in.gopal.helper.TransactionHelpingMapper;
import in.gopal.model.Account;
import in.gopal.model.Transaction;
import in.gopal.model.TransactionType;
import in.gopal.model.User;
import in.gopal.repository.AccountRepository;
import in.gopal.repository.CredentialRepository;
import in.gopal.repository.TransactionRepository;
import in.gopal.repository.UserRepository;
import in.gopal.security.JwtUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class TransactionServiceImpl  implements TransactionService {
	
	private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final UserService userService;
    private final UserRepository userRepository;


	@Override
	public TransactionDto deposit(Long accountId, Double amount) {

	        if (amount <= 0) {
	            throw new RuntimeException("Deposit amount must be positive");
	        }

	        User loggedInUser = userService.getLoggedInUser();
	        System.out.println("Logged in user: " + loggedInUser.getFirstName());

	        Account account = accountRepository.findById(accountId)
	                .filter(Account::getIsActive)
	                .filter(acc -> acc.getUser().getUserId().equals(loggedInUser.getUserId()))
	                .orElseThrow(() ->
	                        new RuntimeException("Unauthorized or account not found"));

	        account.setBalance(account.getBalance() + amount);
	        accountRepository.save(account);

	        Transaction transaction = Transaction.builder()
	                .account(account)
	                .amount(amount)
	                .type(TransactionType.CREDIT)
	                .timestamp(LocalDateTime.now())
	                .build();

	        return TransactionHelpingMapper.map(
	                transactionRepository.save(transaction));
	}


	@Override
	public TransactionDto withdraw(Long accountId, Double amount) {
		if (amount <= 0) {
            throw new RuntimeException("Withdrawal amount must be positive");
        }

        User loggedInUser = userService.getLoggedInUser();

        Account account = accountRepository.findById(accountId)
                .filter(Account::getIsActive)
                .filter(acc -> acc.getUser().getUserId().equals(loggedInUser.getUserId()))
                .orElseThrow(() ->
                        new RuntimeException("Unauthorized or account not found"));

        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance() - amount);
        accountRepository.save(account);

        Transaction transaction = Transaction.builder()
                .account(account)
                .amount(amount)
                .type(TransactionType.DEBIT)
                .timestamp(LocalDateTime.now())
                .build();

        return TransactionHelpingMapper.map(
                transactionRepository.save(transaction));
    }

    // 📜 TRANSACTION HISTORY
    @Override
    public List<TransactionDto> getTransactionsByAccount(Long accountId) {

       // User loggedInUser = userService.getLoggedInUser();
    	Authentication auth = SecurityContextHolder.getContext().getAuthentication(); 
    	String username = auth.getName();
    	
    	User loggedInUser = userRepository.findByCredentialUsername(username)
    							.orElseThrow(() -> new RuntimeException("Logged in user not found"));

        Account account = accountRepository.findById(accountId)
                .filter(a -> a.getUser().getUserId().equals(loggedInUser.getUserId()))
                .orElseThrow(() ->
                        new RuntimeException("Unauthorized or account not found Gopal"));

        return transactionRepository.findByAccountId(accountId)
                .stream()
                .map(TransactionHelpingMapper::map)
                .toList();
    }


	@Override
	public boolean isAccountOwnedByUser(Long accountId, String username) {
		// Fetch account
        Account account = accountRepository.findById(accountId).orElse(null);
        if (account == null) return false;

        // Fetch logged-in user
        User user = userRepository.findByCredentialUsername(username).orElse(null);
        if (user == null) return false;

        // Compare account owner with logged-in user
        return account.getUser().getUserId().equals(user.getUserId());
	}


}
