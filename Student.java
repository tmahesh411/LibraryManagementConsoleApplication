public class Student {
    private int studentId;
    private String studentName;
    private String branch;
    private int year;
    private String mobileNumber;

    public Student() {
    }

    public Student(int studentId, String studentName, String branch, int year, String mobileNumber) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.branch = branch;
        this.year = year;
        this.mobileNumber = mobileNumber;
    }

    public void setStudentDetails(int studentId, String studentName, String branch, int year, String mobileNumber) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.branch = branch;
        this.year = year;
        this.mobileNumber = mobileNumber;
    }

    public Student getStudentDetails() {
        return this;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void displayStudentDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Branch: " + branch);
        System.out.println("Year: " + year);
        System.out.println("Mobile Number: " + mobileNumber);
    }
}
