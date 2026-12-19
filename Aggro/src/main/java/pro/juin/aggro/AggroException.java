package pro.juin.aggro;

/**
 * Error raised when an aggregation cannot be performed. The message is meant for the user.
 */
public class AggroException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public AggroException(String message) {
		super(message);
	}

	public AggroException(String message, Throwable cause) {
		super(message, cause);
	}
}
