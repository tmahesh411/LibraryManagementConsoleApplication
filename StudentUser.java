public class StudentUser extends LibraryUser {

    public StudentUser(int userId, String userName) {
        super(userId, userName,"Student");
    }

    @Override
    public void displayUserDetails() {
        super.displayUserDetails();
    }

    @Override
    public double calculateFine(int lateDays) {
        if (lateDays > 0) {
            return lateDays * 2;
        }
        return 0;
    }
}
