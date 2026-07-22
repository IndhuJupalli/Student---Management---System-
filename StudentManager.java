import java.util.ArrayList;
public class StudentManager {
    ArrayList<Student> students = new ArrayList<>();
    void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully.");
    }
    void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student s : students) {
            s.display();
            System.out.println("-----------------");
        }
    }
}
