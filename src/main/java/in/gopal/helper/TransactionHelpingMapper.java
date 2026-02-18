package in.gopal.helper;

import in.gopal.model.Transaction;
import in.gopal.dto.TransactionDto;

public interface TransactionHelpingMapper {
	
	//DTo -> Entity
	
	public static Transaction map(TransactionDto transactionDto) {
		
		if(transactionDto == null) {
			return null;
		}
		
		Transaction transaction = new Transaction();
		transaction.setTransactionId(transactionDto.getTransactionId());
		transaction.setAmount(transactionDto.getAmount());
		try {
			transaction.setType(transactionDto.getType());
		} catch (Exception e) {
			throw new RuntimeException("Invalid transaction type: " + transactionDto.getType());
		}
		transaction.setTimestamp(transactionDto.getTimestamp());
		
		return transaction;
	}

	//Entity -> DTO
	public static TransactionDto map(Transaction transaction) {
		
		if(transaction == null) {
			return null;
		}
		
		TransactionDto transactionDto = new TransactionDto();
		
		transactionDto.setTransactionId(transaction.getTransactionId());
		transactionDto.setAmount(transaction.getAmount());
		transactionDto.setType(transaction.getType());
		transactionDto.setTimestamp(transaction.getTimestamp());
		
		return transactionDto;
	}
}
