public class IssueRecord {

    private int issueId;
    private int studentId;
    private int bookId;
    private int issueDate;
    private int dueDate;
    private boolean returnStatus;

    public IssueRecord() {
    }

    public int getIssueId() {
        return issueId;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getBookId() {
        return bookId;
    }

    public int getDueDate() {
        return dueDate;
    }

    public boolean isReturnStatus() {
        return returnStatus;
    }

    public boolean checkAvailability(Book b) {
        if (b != null && b.getAvailableQuantity() > 0) {
            return true;
        } else {
            return false;
        }
    }

    public IssueRecord issueBook(int id, Student s, Book b, int issDay, int dDay) {
        if (s == null) {
            System.out.println("Student not found. Please register first.");
            return null;
        }

        if (checkAvailability(b) == false) {
            System.out.println("Book is out of stock.");
            return null;
        }

        issueId = id;
        studentId = s.getStudentId();
        bookId = b.getBookId();
        issueDate = issDay;
        dueDate = dDay;
        returnStatus = false;

        b.updateQuantity(-1);
        System.out.println("Book issued! Issue ID is: " + issueId);
        return this;
    }

    public void returnBook(Student s, Book b, LibraryUser user, int returnDay) {
        if (returnStatus == true) {
            System.out.println("Already returned!");
            return;
        }

        int lateDays = returnDay - dueDate;
        if (lateDays < 0) {
            lateDays = 0;
        }

        double totalFine = user.calculateFine(lateDays);
        double finePerDay = 0;
        if (lateDays > 0) {
            finePerDay = totalFine / lateDays;
        }

        b.updateQuantity(1);
        returnStatus = true;

        System.out.println("----- Return Details -----");
        System.out.println("Student Name: " + s.getStudentName());
        System.out.println("Book Name: " + b.getBookName());
        System.out.println("Issue Day: " + issueDate);
        System.out.println("Due Day: " + dueDate);
        System.out.println("Return Day: " + returnDay);
        System.out.println("Late Days: " + lateDays);
        System.out.println("Fine Per Day: Rs." + finePerDay);
        System.out.println("Total Fine: Rs." + totalFine);
    }

    public void displayIssueDetails() {
        System.out.println("Issue Id: " + issueId);
        System.out.println("Student Id: " + studentId);
        System.out.println("Book Id: " + bookId);
        System.out.println("Issue Day: " + issueDate);
        System.out.println("Due Day: " + dueDate);
        if (returnStatus == true) {
            System.out.println("Status: Returned");
        } else {
            System.out.println("Status: Not Returned");
        }
    }
}
