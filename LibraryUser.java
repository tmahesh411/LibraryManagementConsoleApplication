public class LibraryUser {

    private int userId;
    private String userName;
    private String userType;

    public LibraryUser(int userId, String userName, String userType) {
        this.userId = userId;
        this.userName = userName;
        this.userType = userType;
    }

    public void displayUserDetails() {
        System.out.println("User Id: " + userId);
        System.out.println("User Name: " + userName);
        System.out.println("User Type: " + userType);
    }

    public double calculateFine(int lateDays) {
        return 0;
    }
}
