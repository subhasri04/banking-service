package in.gopal.service;

import java.util.List;

import in.gopal.dto.AccountDto;

public interface AccountService {
	
	AccountDto createAccount(AccountDto dto);
	AccountDto getAccountById(Long accountId);
    List<AccountDto> getAccountsByUser();
    AccountDto deactivateAccount(Long accountId);

}
