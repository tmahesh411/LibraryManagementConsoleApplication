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

    // getters
    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getBranch() {
        return branch;
    }

    public int getYear() {
        return year;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    // setters
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public void setStudentDetails(int id, String name, String br, int yr, String mob) {
        studentId = id;
        studentName = name;
        branch = br;
        year = yr;
        mobileNumber = mob;
    }

    public Student getStudentDetails() {
        return this;
    }

    public void displayStudentDetails() {
        System.out.println("Student Id: " + studentId);
        System.out.println("Name: " + studentName);
        System.out.println("Branch: " + branch);
        System.out.println("Year: " + year);
        System.out.println("Mobile: " + mobileNumber);
    }
}
