package University;

public class Student {
    public String studentID;
    private String firstName;
    private String lastName;
    public int enrollmentYear;
    private double gpa;

    public Student(String studentID, String firstName, String lastName, int enrollmentYear, double gpa) {
        this.studentID = studentID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.enrollmentYear = enrollmentYear;
        this.gpa = gpa;
    }
    public void displayStudentInfo(){
        System.out.println("The student's ID badge is " + studentID);
        System.out.println("Student's first name: " + firstName);
        System.out.println("Student's last name: " + lastName);
        System.out.println("Enrollment Year: " + enrollmentYear);
        System.out.println("GPA: " + gpa);
    }
}
