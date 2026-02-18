package in.gopal.dto;

import lombok.Data;

@Data
public class TransactionRequestDto {
	
    private Long accountId;
    private Double amount;

}
