package com.student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import com.student.customexceptions.InValidAgeException;
import com.student.customexceptions.InvalidNameException;
import com.student.customexceptions.InvalidStudentIDException;

public class Main {

	private static List<Student> studentList;

	public static void main(String[] args) {

		System.out.println(" ***************** STUDENT MANAGEMENT SYSTEM *****************");

		try {
			Student student_1 = new Student("MUGDHA", 35, "S-1");
			student_1.enrollCourse("Chemistry");
			student_1.enrollCourse("AI");
			student_1.enrollCourse("Statistics");
			student_1.printStudentInformation();

			Student student_2 = new Student("DEEKSHA", 35, "S-2");
			student_2.enrollCourse("Chemistry");
			student_2.enrollCourse("AI");
			student_2.enrollCourse("Geography");
			student_2.enrollCourse("Statistics");
			student_2.printStudentInformation();

			Student student_3 = new Student("PRAMOD", 36, "S-3");
			student_3.enrollCourse("Chemistry");
			student_3.printStudentInformation();

			studentList = new ArrayList<Student>();
			studentList.add(student_1);
			studentList.add(student_2);
			studentList.add(student_3);
		} catch (InvalidNameException | InValidAgeException | InvalidStudentIDException e) {
			System.err.println("Failed to create student: " + e.getMessage());
			return;
		}

		/*
		 * String studentID = "S-0"; Student searchStudentResults =
		 * findStudentById(studentID); System.out.println(" Student found by name: ");
		 * 
		 * if (searchStudentResults != null) {
		 * searchStudentResults.printStudentInformation(); }
		 */

		sortByStudentsName(studentList);
	}

	public static Student findStudentById(String studentID) {

		Student result = null;

		try {
			result = studentList.stream().filter(eachItem -> eachItem.getStudentID().equalsIgnoreCase(studentID))
					.findFirst()
					.orElseThrow(() -> new RuntimeException("Student ID: " + studentID + " not found in the list!"));
		} catch (Exception ex) {
			System.err.println(ex.getMessage());
		}

		return result;
	}

	public static void sortByStudentsName(List<Student> studentList) {

		/*
		 * // Comparator<Student> studentNameComparator = new Comparator<Student>() { //
		 * // @Override // public int compare(Student o1, Student o2) { // return
		 * o1.getName().compareTo(o2.getName()); // } // };
		 */

		Comparator<Student> studentNameComparator = (o1, o2) -> o1.getName().compareTo(o2.getName());
		Collections.sort(studentList, studentNameComparator);
		System.out.println("Sorted student list by name: " + studentList);
	}
}