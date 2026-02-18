package in.gopal.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.gopal.dto.TransactionDto;
import in.gopal.dto.TransactionRequestDto;
import in.gopal.service.TransactionService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {
	
	private final TransactionService transactionService;
	
	//Deposit
	@PostMapping("/deposit")
	public ResponseEntity<TransactionDto> deposit(@RequestBody TransactionRequestDto request) {
	    TransactionDto response = transactionService.deposit(
	    		request.getAccountId(), 
	    		request.getAmount()	
	    		);
		return ResponseEntity.ok(response);
	}
	
	//Withdraw
	@PostMapping("/withdraw")
	public ResponseEntity<TransactionDto> withdraw(@RequestBody TransactionRequestDto request) {
	    TransactionDto response = transactionService.withdraw(
	    		request.getAccountId(), 
	    		request.getAmount()	
	    		);
		return ResponseEntity.ok(response);
	}
	
	//Transaction History
	@GetMapping("/account/{accountId}")
	public ResponseEntity<List<TransactionDto>> getTransactionHistory(@PathVariable Long accountId, Authentication authentication) {
		
		String username = authentication.getName();
		
		System.out.println("Logged in user: " + username);
		
		// Check if the account belongs to the logged-in user
        if (!transactionService.isAccountOwnedByUser(accountId, username)) {
        	System.out.println("Unauthorized access attempt by user: " + username);
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

	    List<TransactionDto> transactions = transactionService.getTransactionsByAccount(accountId);
	    
	    System.out.println("Number of transactions found: " + transactions.size());
	    
	    if (transactions.isEmpty()) {
	        return ResponseEntity.noContent().build();
	    }
	    
		return ResponseEntity.ok(transactions);
	}

}
