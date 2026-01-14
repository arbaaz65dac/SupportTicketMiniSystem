package com.anka.SupportTicketApplication.exception;

public class UnauthorizedException extends ApiException {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public UnauthorizedException(String message) {
        super(message);
    }
}
