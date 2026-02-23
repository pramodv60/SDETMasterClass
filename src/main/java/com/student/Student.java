package com.student;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import com.student.customexceptions.InValidAgeException;
import com.student.customexceptions.InvalidNameException;
import com.student.customexceptions.InvalidStudentIDException;

public class Student {

    private static final Pattern NAME_PATTERN = Pattern.compile("^[a-zA-Z\\s]+$");
    private static final Pattern STUDENT_ID_PATTERN = Pattern.compile("S-[0-9]+$");

    private String name;
    private int age;
    private String studentID;
    private List<String> courses;

    public Student(String name, int age, String studentID)
            throws InValidAgeException, InvalidNameException, InvalidStudentIDException {
        validateAge(age);
        validateName(name);
        validateStudentID(studentID);
        this.name = name;
        this.age = age;
        this.studentID = studentID;
        this.courses = new ArrayList<String>();
    }

    public String getName() {
        return name;
    }

    public String getStudentID() {
        return studentID;
    }

    public void enrollCourse(String courseName) {
        if (this.courses != null) {
            if (this.courses.contains(courseName)) {
                System.out.println(
                        "Student is already enrolled into: " + courseName + ". Skipping this and moving on ...!");
            } else {
                this.courses.add(courseName);
            }
        }
    }

    @Override
    public String toString() {
        return "Student [name=" + name + ", age=" + age + ", studentID=" + studentID + ", courses=" + courses + "]";
    }

    public void printStudentInformation() {

        System.out.println("\n " + " ============ STUDENT INFORMATION ============");
        System.out.println(" Student name: " + this.name);
        System.out.println(" Student age: " + this.age);
        System.out.println(" Student ID: " + this.studentID);
        System.out.println(" Courses enrolled: " + this.courses);
    }

    /** Static validation for use before creating a Student (fail-fast on invalid input). */
    public static void validateAge(int age) throws InValidAgeException {
        if (age < 35 || age >= 99) {
            throw new InValidAgeException("Age must be between 35 and 98 (inclusive).");
        }
    }

    /** Static validation for use before creating a Student (fail-fast on invalid input). */
    public static void validateName(String name) throws InvalidNameException {
        if (name == null || !NAME_PATTERN.matcher(name.trim()).matches()) {
            throw new InvalidNameException(
                    "Name must contain only letters and spaces. Got: " + name);
        }
    }

    /** Static validation for use before creating a Student (fail-fast on invalid input). */
    public static void validateStudentID(String studentID) throws InvalidStudentIDException {
        if (studentID == null || !STUDENT_ID_PATTERN.matcher(studentID.trim()).matches()) {
            throw new InvalidStudentIDException(
                    "Invalid Student ID. Must match S- followed by digits (e.g. S-123).");
        }
    }
}
