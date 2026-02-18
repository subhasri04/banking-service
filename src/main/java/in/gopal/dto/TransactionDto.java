package in.gopal.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;

import in.gopal.model.TransactionType;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class TransactionDto {
	
	private Long transactionId;
    private Double amount;
    private TransactionType type; // DEPOSIT / WITHDRAWAL
    private LocalDateTime timestamp;
    
    @JsonProperty("account")
    private AccountDto accountDto;

}
