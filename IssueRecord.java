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

    public boolean checkAvailability(Book book) {
        return book != null && book.getAvailableQuantity() >= 0;
    }

    public IssueRecord issueBook(int issueId, Student student, Book book, int issueDate, int dueDate) {
        if (student == null) {
            System.out.println("Student is not registered.");
            return null;
        }

        if (!checkAvailability(book)) {
            System.out.println("Book is not available (quantity is 0).");
            return null;
        }

        this.issueId = issueId;
        this.studentId = student.getStudentId();
        this.bookId = book.getBookId();
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.returnStatus = true;

        book.updateQuantity(-1);
        System.out.println("Book issued successfully. Issue ID: " + issueId);
        return this;
    }

    public void returnBook(Student student, Book book, LibraryUser user, int returnDay) {
        if (returnStatus) {
            System.out.println("This book has already been returned.");
            return;
        }

        int lateDays = returnDay - dueDate;
        if (lateDays < 0) {
            lateDays = 0;
        }

        double totalFine = user.calculateFine(lateDays);
        double finePerDay = (lateDays > 0) ? (totalFine / lateDays) : 0;

        book.updateQuantity(1);
        this.returnStatus = false;

        System.out.println("Student Name: " + student.getStudentName());
        System.out.println("Book Name: " + book.getBookName());
        System.out.println("Issue Day: " + issueDate);
        System.out.println("Due Day: " + dueDate);
        System.out.println("Return Day: " + returnDay);
        System.out.println("Late Days: " + lateDays);
        System.out.println("Fine Per Day: Rs." + finePerDay);
        System.out.println("Total Fine: Rs." + totalFine);
    }

    public void displayIssueDetails() {
        System.out.println("Issue ID: " + issueId);
        System.out.println("Student ID: " + studentId);
        System.out.println("Book ID: " + bookId);
        System.out.println("Issue Day: " + issueDate);
        System.out.println("Due Day: " + dueDate);
        System.out.println("Return Status: " + (returnStatus ? "Returned" : "Issued"));
    }
}
