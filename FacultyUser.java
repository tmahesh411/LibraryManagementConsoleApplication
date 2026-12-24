public class FacultyUser extends LibraryUser {

    public FacultyUser(int userId, String userName) {
        super(userId, userName, "Faculty");
    }

    @Override
    public void displayUserDetails() {
        super.displayUserDetails();
    }

    @Override
    public double calculateFine(int lateDays) {
        if (lateDays > 0) {
            return lateDays * 2;
        } else {
            return 0;
        }
    }
}
