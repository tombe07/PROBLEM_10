import University.Student;
import AddStudents.StudentService;

public class Main {
    public static void main(String[] args) {
        new Student("NU-201", "Patrick", "John", 2022, 3.0).displayStudentInfo();
        new StudentService("Year 2 semester 2",2024).showStudentInfo();
    }
}
