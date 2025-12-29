package com.kv.error;

public class ActorNotFoundException extends RuntimeException {

	public ActorNotFoundException() {
		super();
	}
	public ActorNotFoundException(String msg) {
		super(msg);
	}
}
