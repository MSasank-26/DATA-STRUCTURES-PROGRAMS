/*
Question:
Write a program that takes the details of Students
(name, roll number, address, CGPA)
and sort it in a non-decreasing order using Selection sort
based on CGPA.
*/

import java.util.Scanner;

class Student {

    String name;
    int rollNumber;
    String address;
    double cgpa;

    Student(String name, int rollNumber, String address, double cgpa) {

        this.name = name;
        this.rollNumber = rollNumber;
        this.address = address;
        this.cgpa = cgpa;
    }
}

public class StudentSelectionSort {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        Student[] students = new Student[n];

        // Input student details
        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter details of Student " + (i + 1));

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Roll Number: ");
            int roll = sc.nextInt();
            sc.nextLine();

            System.out.print("Address: ");
            String address = sc.nextLine();

            System.out.print("CGPA: ");
            double cgpa = sc.nextDouble();
            sc.nextLine();

            students[i] = new Student(name, roll, address, cgpa);
        }

        // Selection Sort based on CGPA
        for (int i = 0; i < n - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < n; j++) {

                if (students[j].cgpa < students[minIndex].cgpa) {
                    minIndex = j;
                }
            }

            Student temp = students[i];
            students[i] = students[minIndex];
            students[minIndex] = temp;
        }

        // Display sorted students
        System.out.println("\nStudents Sorted by CGPA:");

        for (Student s : students) {

            System.out.println("--------------------------------");
            System.out.println("Name: " + s.name);
            System.out.println("Roll Number: " + s.rollNumber);
            System.out.println("Address: " + s.address);
            System.out.println("CGPA: " + s.cgpa);
        }

        sc.close();
    }
}
