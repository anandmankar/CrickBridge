package com.crickbridge.exceptions.customexception;

public class AuthenticationException  extends RuntimeException{

	public AuthenticationException(String msg) {
		super(msg);
	}

}
