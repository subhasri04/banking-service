package in.gopal.helper;

import in.gopal.dto.AccountDto;
import in.gopal.model.Account;

public interface AccountHelpingMapper {
	
	//DTO -> Entity
	
	public static Account map(AccountDto accountDto) {
		if(accountDto == null) {
			return null;
		}
		
		Account account = new Account();
		account.setId(accountDto.getAccountId());
		account.setAccountType(accountDto.getAccountType());
		account.setBalance(accountDto.getBalance());
		account.setIsActive(accountDto.getIsActive());
		
		return account;
	}
	
	//Entity -> DTO
	
	public static AccountDto map(Account account) {
		if(account == null) {
			return null;
		}
		
		AccountDto accountDto = new AccountDto();
		accountDto.setAccountId(account.getId());
		accountDto.setAccountType(account.getAccountType());
		accountDto.setBalance(account.getBalance());
		accountDto.setIsActive(account.getIsActive());
		
		return accountDto;
	}
	
}
