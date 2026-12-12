
package JAVA_LAB_PRACTICAL;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Comparator;
import java.util.Scanner;

public class Lab01_StudentRecordManager {

    // Student class
    static class Student {

        int rollNo;
        String name;
        double marks;

        // Constructor
        Student(int rollNo, String name, double marks) {
            this.rollNo = rollNo;
            this.name = name;
            this.marks = marks;
        }

        // Display student details
        void display() {
            System.out.println("Roll No: " + rollNo);
            System.out.println("Name: " + name);
            System.out.println("Marks: " + marks);
            System.out.println("----------------------");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ArrayList stores student records
        ArrayList<Student> students = new ArrayList<>();

        // HashSet maintains unique IDs and names
        HashSet<Integer> uniqueIDs = new HashSet<>();
        HashSet<String> uniqueNames = new HashSet<>();

        // HashMap provides fast searching using roll number
        HashMap<Integer, Student> studentMap = new HashMap<>();

        int choice;

        do {

            System.out.println("\n===== STUDENT RECORD MANAGER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Sort Students by Marks");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

            // ADD STUDENT
            case 1:

                System.out.print("Enter Roll Number: ");
                int roll = sc.nextInt();

                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Marks: ");
                double marks = sc.nextDouble();

                if (uniqueIDs.contains(roll)) {
                    System.out.println("Roll Number already exists!");
                }
                else if (uniqueNames.contains(name)) {
                    System.out.println("Student Name already exists!");
                }
                else {

                    Student s = new Student(roll, name, marks);

                    students.add(s);
                    uniqueIDs.add(roll);
                    uniqueNames.add(name);
                    studentMap.put(roll, s);

                    System.out.println("Student added successfully!");
                }

                break;

            // DISPLAY STUDENTS
            case 2:

                if (students.isEmpty()) {
                    System.out.println("No student records found!");
                }
                else {

                    System.out.println("\nStudent Records:");

                    for (Student s : students) {
                        s.display();
                    }
                }

                break;

            // SEARCH STUDENT
            case 3:

                System.out.print("Enter Roll Number to search: ");
                roll = sc.nextInt();

                Student found = studentMap.get(roll);

                if (found != null) {
                    System.out.println("\nStudent Found:");
                    found.display();
                }
                else {
                    System.out.println("Student not found!");
                }

                break;

            // UPDATE STUDENT
            case 4:

                System.out.print("Enter Roll Number to update: ");
                roll = sc.nextInt();

                found = studentMap.get(roll);

                if (found != null) {

                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Marks: ");
                    double newMarks = sc.nextDouble();

                    if (!newName.equals(found.name)
                            && uniqueNames.contains(newName)) {

                        System.out.println("Name already exists!");

                    }
                    else {

                        uniqueNames.remove(found.name);
                        found.name = newName;
                        found.marks = newMarks;
                        uniqueNames.add(newName);

                        System.out.println("Student updated successfully!");
                    }

                }
                else {
                    System.out.println("Student not found!");
                }

                break;

            // DELETE STUDENT
            case 5:

                System.out.print("Enter Roll Number to delete: ");
                roll = sc.nextInt();

                found = studentMap.remove(roll);

                if (found != null) {

                    students.remove(found);
                    uniqueIDs.remove(roll);
                    uniqueNames.remove(found.name);

                    System.out.println("Student deleted successfully!");

                }
                else {
                    System.out.println("Student not found!");
                }

                break;

            // SORT STUDENTS BY MARKS
            case 6:

                students.sort(
                    Comparator.comparingDouble(s -> s.marks)
                );

                System.out.println("\nStudents Sorted by Marks:");

                for (Student s : students) {
                    s.display();
                }

                break;

            // EXIT
            case 7:

                System.out.println("Exiting Student Record Manager...");
                break;

            default:

                System.out.println("Invalid choice!");

            }

        } while (choice != 7);

        sc.close();
    }
}
