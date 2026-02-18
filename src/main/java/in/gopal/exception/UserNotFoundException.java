package in.gopal.exception;

public class UserNotFoundException extends RuntimeException {

	private String errorCode;

	public UserNotFoundException(String message) {
		super(message);
		
	}

}
