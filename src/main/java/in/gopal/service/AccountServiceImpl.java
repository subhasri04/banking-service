package in.gopal.service;

import java.util.List;

import org.springframework.stereotype.Service;

import in.gopal.dto.AccountDto;
import in.gopal.helper.AccountHelpingMapper;
import in.gopal.model.Account;
import in.gopal.model.User;
import in.gopal.repository.AccountRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
	
	private final AccountRepository accountRepository;
	private final UserService userService;
	
	//User getLoggedInUser =  userService.getLoggedInUser();
	

	@Override
	public AccountDto createAccount(AccountDto dto) {
		
		User loggedInUser = userService.getLoggedInUser();
		
		Account account = AccountHelpingMapper.map(dto);
		account.setUser(loggedInUser);
		
		return AccountHelpingMapper.map(accountRepository.save(account));
	}

	@Override
	public AccountDto getAccountById(Long accountId) {
		
		User loggedInUser = userService.getLoggedInUser();
		
		Account account = accountRepository.findById(accountId)
						  .filter(acc -> acc.getUser().getUserId().equals(loggedInUser.getUserId()))
						  .orElseThrow(() -> 
						  new RuntimeException("Account not found"));
		
		return AccountHelpingMapper.map(account);
	}

	@Override
	public List<AccountDto> getAccountsByUser() {
		
	//	User loggedInUser = userService.getLoggedInUser();
		
//		return accountRepository.findByUser(loggedInUser)
//								.stream()
//								.map(n-> AccountHelpingMapper.map(n))
//								.toList();
		return null;
	}

	@Override
	public AccountDto deactivateAccount(Long accountId) {
		User loggedInUser = userService.getLoggedInUser();
		Account account = accountRepository.findById(accountId)
				.filter(acc -> acc.getUser().equals(loggedInUser.getUserId()))
				.orElseThrow(() -> new RuntimeException("Account not found"));
		
		account.setIsActive(false);
		return AccountHelpingMapper.map(accountRepository.save(account));
	}

}
