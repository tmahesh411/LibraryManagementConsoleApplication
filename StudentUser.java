public class StudentUser extends LibraryUser {

    public StudentUser(int userId, String userName) {
        super(userId, userName, "Student");
    }

    // Override the parrent class method for display user details 
    //call parrenmt class using super keword
    public void displayUserDetails() {
        super.displayUserDetails();
    }

    
    public double calculateFine(int lateDays) {
        if (lateDays > 0) {
            return lateDays * 5;
        } else {
            return 0;
        }
    }
}
