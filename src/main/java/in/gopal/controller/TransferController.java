package in.gopal.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.gopal.service.TransferRequestDto;
import in.gopal.service.TransferService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/transfers")
@RequiredArgsConstructor
public class TransferController {
	
	private final TransferService transferService;
	
	@PostMapping
	public ResponseEntity<String> transferFunds(@Valid @RequestBody TransferRequestDto transferRequest) {
		
		transferService.transfer(transferRequest);
		return ResponseEntity.ok("Transfer successful");
	}

}
