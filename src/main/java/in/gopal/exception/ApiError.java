package in.gopal.exception;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ApiError {
	
	private String path;
	private String message;
	private int status;
	private String errorCode;
	private LocalDateTime timestamp;
	
}
