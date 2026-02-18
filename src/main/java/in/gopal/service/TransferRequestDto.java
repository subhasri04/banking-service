package in.gopal.service;

import lombok.Data;

@Data
public class TransferRequestDto {
	
	    private Long fromAccountId;
	    private Long toAccountId;
	    private Double amount;
	

}
