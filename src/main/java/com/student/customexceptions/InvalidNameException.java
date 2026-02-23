package com.student.customexceptions;

public class InvalidNameException extends Exception {

	public InvalidNameException(String exceptionMessage) {
		super(exceptionMessage);
	}
}