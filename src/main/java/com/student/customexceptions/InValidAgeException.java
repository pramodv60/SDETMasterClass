package com.student.customexceptions;

public class InValidAgeException extends Exception {

	public InValidAgeException(String exceptionMessage) {
		super(exceptionMessage);
	}
}