package in.gopal.exception;

import java.net.Authenticator.RequestorType;
import java.time.LocalDateTime;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<ApiError> handleUserNotFoundException(UserNotFoundException ex, HttpServletRequest request) {
		
		ApiError error = ApiError.builder()
				.timestamp(LocalDateTime.now())
				.status(HttpStatus.NOT_FOUND.value())
				.message(ex.getMessage())
				.errorCode(HttpStatus.NOT_FOUND.name())
				.path(request.getRequestURI())
				.build();
		return new ResponseEntity<ApiError>(error, HttpStatus.NOT_FOUND);
	}
	
	// CREDENTIAL NOT FOUND
	@ExceptionHandler(CredentialNotFoundException.class)
	public ResponseEntity<ApiError> handleCredentialNotFoundException(CredentialNotFoundException ex, HttpServletRequest request) {
		
		 ApiError error =ApiError.builder()
				 		.timestamp(LocalDateTime.now())
						.message(ex.getMessage())
						.errorCode(HttpStatus.NOT_FOUND.name())
						.status(HttpStatus.NOT_FOUND.value())
						.path(request.getRequestURI())
						.build();
		 
		 return new ResponseEntity<ApiError>(error, HttpStatus.NOT_FOUND);
	}
	
	 // UNAUTHORIZED ACCESS
	@ExceptionHandler(SecurityHandler.class)
	public ResponseEntity<ApiError> handleUnauthorized(SecurityException ex, HttpServletRequest request){
		
		ApiError error = ApiError.builder()
				.timestamp(LocalDateTime.now())
				.message(ex.getMessage())
				.errorCode(HttpStatus.NOT_FOUND.name())
				.status(HttpStatus.NOT_FOUND.value())
				.path(request.getRequestURI())
				.build();
		
		return new ResponseEntity<ApiError>(error, HttpStatus.NOT_FOUND);
		
		
	}
	
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ApiError> handleDataIntegrityViolationException(DataIntegrityViolationException ex) {
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(ApiError.builder()
						.message(ex.getMessage())
						.errorCode("DATA_INTEGRITY_VIOLATION")
						.timestamp(LocalDateTime.now())
						.build());
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiError> handleGenericException(Exception ex, HttpServletRequest request) {
		//ex.printStackTrace();
		
		ApiError error = ApiError.builder()
						.status(HttpStatus.INTERNAL_SERVER_ERROR.value())
						.message("Something went wrong")
						.errorCode(HttpStatus.INTERNAL_SERVER_ERROR.name())
						.timestamp(LocalDateTime.now())
						.path(request.getRequestURI())
						.build();
		 return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
	}
	
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiError> handleValidationErrors(MethodArgumentNotValidException ex) {
		
		String errorMessage = ex.getBindingResult()
				.getFieldErrors()
				.get(0)
				.getDefaultMessage();
		
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(ApiError.builder()
						.message(errorMessage)
						.errorCode("VALIDATION_FAILED")
						.timestamp(LocalDateTime.now())
						.build());
	}
	
}
