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
}
