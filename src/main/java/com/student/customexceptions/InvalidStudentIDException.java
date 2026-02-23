package com.student.customexceptions;

public class InvalidStudentIDException extends Exception {

	public InvalidStudentIDException(String exceptionMessage) {
		super(exceptionMessage);
	}
}