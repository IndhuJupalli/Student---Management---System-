import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       StudentManager manager = new StudentManager();
       System.out.print("Enter Student ID: ");
       int id = sc.nextInt();
       sc.nextLine();
       System.out.print("Enter Student Name: ");
       String name = sc.nextLine();
       System.out.print("Enter  Student Age: ");
       int age = sc.nextInt();
       sc.nextLine();
       System.out.print("Enter Student Course: ");
       String course = sc.nextLine();
       Student student = new Student(id, name, age, course);
       manager.addStudent(student);
       System.out.println("\nStudent Details:");
       manager.viewStudents();
       sc.close();
    } 
}