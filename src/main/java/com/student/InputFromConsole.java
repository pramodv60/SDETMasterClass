package com.student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import com.student.customexceptions.InValidAgeException;
import com.student.customexceptions.InvalidNameException;
import com.student.customexceptions.InvalidStudentIDException;

public class InputFromConsole {

    private static List<Student> studentList;

    public static void main(String[] args) {

        studentList = new ArrayList<>();
        try (Scanner scanner = new Scanner(System.in)) {
            int choice = 0;
            String studentID = null;
            boolean displayChoices = true;

            while (displayChoices) {

            System.out.println(" ***************** SELECT *****************");
            System.out.println(" 1. Register a Student");
            System.out.println(" 2. Find Students by Student ID");
            System.out.println(" 3. List All Student Information");
            System.out.println(" 4. List Student Information in sorted order");
            System.out.println(" 5. Exit");

            System.out.println("Enter your choice between 1 to 5: ");
            try {
                choice = scanner.nextInt();
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("Invalid input. Please enter a number between 1 and 5.");
                continue;
            }

            switch (choice) {

                case 1:
                    captureStudentInformation(scanner);
                    break;

                case 2:
                    System.out.println("Enter Student ID to find: ");
                    studentID = scanner.next();
                    findStudentById(studentID);
                    break;

                case 3:
                    printStudentInformation();
                    break;

                case 4:
                    sortByStudentsName();
                    break;

                case 5:
                    displayChoices = false;
                    break;

                default:
                    System.out.println("Invalid choice!!");
                }
            }
        }
    }

    public static void captureStudentInformation(Scanner scanner) {

        int coursesToEnroll = 0;
        Student student = null;
        String studentName = null;
        String studentID = null;
        int age = 0;

        // 1. Name – validate immediately; fail and exit on first invalid value
        System.out.println("Enter Student name: ");
        studentName = scanner.next().trim();
        try {
            Student.validateName(studentName);
        } catch (InvalidNameException e) {
            System.err.println("Registration failed: " + e.getMessage());
            return;
        }

        // 2. Age – validate immediately
        System.out.println("Enter Student age: ");
        try {
            age = scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine();
            System.err.println("Registration failed: Age must be a number.");
            return;
        }
        try {
            Student.validateAge(age);
        } catch (InValidAgeException e) {
            System.err.println("Registration failed: " + e.getMessage());
            return;
        }

        // 3. Student ID – validate immediately
        System.out.println("Enter Student ID: ");
        studentID = scanner.next().trim();
        try {
            Student.validateStudentID(studentID);
        } catch (InvalidStudentIDException e) {
            System.err.println("Registration failed: " + e.getMessage());
            return;
        }

        // 4. Number of courses
        System.out.println("Enter number of courses to enrol: ");
        try {
            coursesToEnroll = scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine();
            System.err.println("Registration failed: Number of courses must be a number.");
            return;
        }

        try {
            student = new Student(studentName, age, studentID);

            while (coursesToEnroll > 0) {
                System.out.println("Enter Course name : ");
                student.enrollCourse(scanner.next().trim());
                --coursesToEnroll;
            }

            studentList.add(student);
            System.out.println("Student registered successfully.");
        } catch (InvalidNameException | InValidAgeException | InvalidStudentIDException e) {
            System.err.println("Registration failed: " + e.getMessage());
        }
    }

    private static boolean isNotBlank(String s) {
        return s != null && !s.trim().isEmpty();
    }

    public static Student findStudentById(String studentID) {

        Student result = null;

        if (isNotBlank(studentID)) {
            try {
                result = studentList.stream()
                        .filter(eachItem -> eachItem.getStudentID().equalsIgnoreCase(studentID))
                        .findFirst()
                        .orElseThrow(() -> new RuntimeException(
                                "Student ID: " + studentID + " not found in the list!"));

                System.out.println(" Student found! Details are:  ");
                result.printStudentInformation();
            } catch (Exception ex) {
                System.err.println(ex.getMessage());
            }
        }

        return result;
    }

    public static void sortByStudentsName() {

        if (!studentList.isEmpty()) {
            Collections.sort(studentList, Comparator.comparing(Student::getName));
            System.out.println("Sorted student list by name: " + studentList);
        } else {
            System.out.println("Student list is empty!");
        }
    }

    public static void printStudentInformation() {

        if (!studentList.isEmpty()) {
            for (Student eachStudent : studentList) {
                System.out.println(eachStudent);
            }
        } else {
            System.out.println("Student list is empty!");
        }
    }
}
