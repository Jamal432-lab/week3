package StundentRecordSystem;

// StudentManager.java
import java.util.*;

public class StudentManager {

    // Fixed-size Array
    private Student[] studentArray =
            new Student[100];

    // Dynamic storage
    private ArrayList<Student> studentList =
            new ArrayList<>();

    // Fast retrieval
    private HashMap<Integer, Student> studentMap =
            new HashMap<>();

    private int count = 0;

    // Add Student
    public void addStudent(Student student) {

        if (count < studentArray.length) {

            studentArray[count] = student;
            count++;
        }

        studentList.add(student);

        studentMap.put(
                student.getId(),
                student
        );

        System.out.println(
                "Student added successfully."
        );
    }

    // View Students
    public void viewStudents() {

        if (studentList.isEmpty()) {

            System.out.println(
                    "No students found."
            );

            return;
        }

        for (Student student :
                studentList) {

            System.out.println(student);
        }
    }

    // Search Student
    public void searchStudent(int id) {

        Student student =
                studentMap.get(id);

        if (student != null) {

            System.out.println(
                    "Student Found:"
            );

            System.out.println(student);

        } else {

            System.out.println(
                    "Student not found."
            );
        }
    }

    // Update Student
    public void updateStudent(int id,
                              String newName,
                              int newAge,
                              double newGpa) {

        Student student =
                studentMap.get(id);

        if (student != null) {

            student.setName(newName);
            student.setAge(newAge);
            student.setGpa(newGpa);

            System.out.println(
                    "Student updated."
            );

        } else {

            System.out.println(
                    "Student not found."
            );
        }
    }

    // Delete Student
    public void deleteStudent(int id) {

        Student student =
                studentMap.get(id);

        if (student != null) {

            studentList.remove(student);

            studentMap.remove(id);

            System.out.println(
                    "Student deleted."
            );

        } else {

            System.out.println(
                    "Student not found."
            );
        }
    }

    // Sort by Name
    public void sortByName() {

        Collections.sort(
                studentList,
                new SortByName()
        );

        System.out.println(
                "Sorted by Name."
        );
    }

    // Sort by GPA
    public void sortByGPA() {

        Collections.sort(
                studentList,
                new SortByGPA()
        );

        System.out.println(
                "Sorted by GPA."
        );
    }

    // Sort by Age
    public void sortByAge() {

        Collections.sort(
                studentList,
                new SortByAge()
        );

        System.out.println(
                "Sorted by Age."
        );
    }
}