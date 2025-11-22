package AddStudents;

public class StudentService {
    private String currentSemester;
    private int finishSemester;

    public StudentService(String currentSemester, int finishSemester) {
        this.currentSemester = currentSemester;
        this.finishSemester = finishSemester;
    }
    public void showStudentInfo(){
        System.out.println("Student is currently in: " + currentSemester);
        System.out.println("The student will finish hi/her semester by: " + finishSemester);
    }
}
