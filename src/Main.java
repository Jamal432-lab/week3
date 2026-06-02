// Main.java
import StundentRecordSystem.Student;
import StundentRecordSystem.StudentManager;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        StudentManager manager =
                new StudentManager();

        Scanner scanner =
                new Scanner(System.in);

        boolean running = true;

        while (running) {

            System.out.println(
                    "\n===== STUDENT RECORD SYSTEM ====="
            );

            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Sort By Name");
            System.out.println("7. Sort By GPA");
            System.out.println("8. Sort By Age");
            System.out.println("9. Exit");

            System.out.print(
                    "Choose option: "
            );

            int choice =
                    scanner.nextInt();

            switch (choice) {

                // ADD
                case 1:

                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Name: ");
                    String name =
                            scanner.nextLine();

                    System.out.print("Enter Age: ");
                    int age = scanner.nextInt();

                    System.out.print("Enter GPA: ");
                    double gpa =
                            scanner.nextDouble();

                    Student student =
                            new Student(
                                    id,
                                    name,
                                    age,
                                    gpa
                            );

                    manager.addStudent(student);

                    break;

                // VIEW
                case 2:

                    manager.viewStudents();

                    break;

                // SEARCH
                case 3:

                    System.out.print(
                            "Enter Student ID: "
                    );

                    int searchId =
                            scanner.nextInt();

                    manager.searchStudent(searchId);

                    break;

                // UPDATE
                case 4:

                    System.out.print(
                            "Enter Student ID: "
                    );

                    int updateId =
                            scanner.nextInt();

                    scanner.nextLine();

                    System.out.print(
                            "Enter New Name: "
                    );

                    String newName =
                            scanner.nextLine();

                    System.out.print(
                            "Enter New Age: "
                    );

                    int newAge =
                            scanner.nextInt();

                    System.out.print(
                            "Enter New GPA: "
                    );

                    double newGpa =
                            scanner.nextDouble();

                    manager.updateStudent(
                            updateId,
                            newName,
                            newAge,
                            newGpa
                    );

                    break;

                // DELETE
                case 5:

                    System.out.print(
                            "Enter Student ID: "
                    );

                    int deleteId =
                            scanner.nextInt();

                    manager.deleteStudent(deleteId);

                    break;

                // SORT NAME
                case 6:

                    manager.sortByName();

                    manager.viewStudents();

                    break;

                // SORT GPA
                case 7:

                    manager.sortByGPA();

                    manager.viewStudents();

                    break;

                // SORT AGE
                case 8:

                    manager.sortByAge();

                    manager.viewStudents();

                    break;

                // EXIT
                case 9:

                    running = false;

                    System.out.println(
                            "Exiting system..."
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid option."
                    );
            }
        }

        scanner.close();
    }
}