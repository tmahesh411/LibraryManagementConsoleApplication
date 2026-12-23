import java.util.Scanner;

public class TestLibrary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library("College Library", 50, 50);
        IssueRecord[] issueRecords = new IssueRecord[50];
        int nextIssueId = 1;
        int choice;

        do {
            System.out.println("\n==============================");
            System.out.println("  LIBRARY MANAGEMENT SYSTEM");
            System.out.println("==============================");
            System.out.println("1. Add New Book");
            System.out.println("2. Register New Student");
            System.out.println("3. Display All Books");
            System.out.println("4. Display All Students");
            System.out.println("5. Search Book");
            System.out.println("6. Search Student");
            System.out.println("7. Issue Book");
            System.out.println("8. Return Book");
            System.out.println("9. Display All Issued Books");
            System.out.println("10. Display Available Books");
            System.out.println("11. Display Student Issued Books");
            System.out.println("12. Display Fine Details");
            System.out.println("13. Exit");
            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int bookId = sc.nextInt();
                    System.out.print("Enter Book Name: ");
                    String bookName = sc.nextLine();
                    System.out.print("Enter Author Name: ");
                    String authorName = sc.nextLine();
                    System.out.print("Enter Publisher Name: ");
                    String publisherName = sc.nextLine();
                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Enter Available Quantity: ");
                    int quantity = sc.nextInt();

                    Book book = new Book(bookId, bookName, authorName, publisherName, price, quantity);
                    library.addBook(book);
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    int studentId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Student Name: ");
                    String studentName = sc.nextLine();
                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine();
                    System.out.print("Enter Year: ");
                    int year = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Mobile Number: ");
                    String mobile = sc.nextLine();

                    Student student = new Student(studentId, studentName, branch, year, mobile);
                    library.addStudent(student);
                    break;

                case 3:
                    library.displayAllBooks();
                    break;

                case 4:
                    library.displayAllStudents();
                    break;

                case 5:
                    System.out.print("Enter Book ID to Search: ");
                    int searchBookId = sc.nextInt();
                    boolean bookFound = false;
                    for (Book b : library.getBooks()) {
                        if (b != null && b.getBookId() == searchBookId) {
                            b.displayBookDetails();
                            bookFound = true;
                            break;
                        }
                    }
                    if (!bookFound) {
                        System.out.println("Book not found.");
                    }
                    break;

                case 6:
                    System.out.print("Enter Student ID to Search: ");
                    int searchStudentId = sc.nextInt();
                    boolean studentFound = false;
                    for (Student s : library.getStudents()) {
                        if (s != null && s.getStudentId() == searchStudentId) {
                            s.displayStudentDetails();
                            studentFound = true;
                            break;
                        }
                    }
                    if (!studentFound) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 7:
                    System.out.print("Enter Student ID: ");
                    int issueStudentId = sc.nextInt();
                    System.out.print("Enter Book ID: ");
                    int issueBookId = sc.nextInt();
                    System.out.print("Enter Issue Day: ");
                    int issueDay = sc.nextInt();
                    System.out.print("Enter Due Day: ");
                    int dueDay = sc.nextInt();

                    Student selectedStudent = null;
                    for (Student s : library.getStudents()) {
                        if (s != null && s.getStudentId() == issueStudentId) {
                            selectedStudent = s;
                            break;
                        }
                    }

                    Book selectedBook = null;
                    for (Book b : library.getBooks()) {
                        if (b != null && b.getBookId() == issueBookId) {
                            selectedBook = b;
                            break;
                        }
                    }

                    IssueRecord newRecord = new IssueRecord();
                    IssueRecord issued = newRecord.issueBook(nextIssueId, selectedStudent, selectedBook, issueDay, dueDay);

                    if (issued != null) {
                        for (int i = 0; i < issueRecords.length; i++) {
                            if (issueRecords[i] == null) {
                                issueRecords[i] = issued;
                                nextIssueId++;
                                break;
                            }
                        }
                    }
                    break;

                case 8:
                    System.out.print("Enter Issue ID to Return: ");
                    int returnIssueId = sc.nextInt();
                    IssueRecord recordToReturn = null;
                    for (IssueRecord r : issueRecords) {
                        if (r != null && r.getIssueId() == returnIssueId) {
                            recordToReturn = r;
                            break;
                        }
                    }

                    if (recordToReturn == null) {
                        System.out.println("Issue record not found.");
                        break;
                    }

                    System.out.print("Enter Return Day: ");
                    int returnDay = sc.nextInt();
                    System.out.print("User Type (1. Student, 2. Faculty): ");
                    int userTypeChoice = sc.nextInt();

                    Student returnStudent = null;
                    for (Student s : library.getStudents()) {
                        if (s != null && s.getStudentId() == recordToReturn.getStudentId()) {
                            returnStudent = s;
                            break;
                        }
                    }

                    Book returnBook = null;
                    for (Book b : library.getBooks()) {
                        if (b != null && b.getBookId() == recordToReturn.getBookId()) {
                            returnBook = b;
                            break;
                        }
                    }

                    LibraryUser user;
                    if (userTypeChoice == 2) {
                        user = new FacultyUser(returnStudent.getStudentId(), returnStudent.getStudentName());
                    } else {
                        user = new StudentUser(returnStudent.getStudentId(), returnStudent.getStudentName());
                    }

                    recordToReturn.returnBook(returnStudent, returnBook, user, returnDay);
                    break;

                case 9:
                    boolean anyIssued = false;
                    for (IssueRecord r : issueRecords) {
                        if (r != null) {
                            r.displayIssueDetails();
                            System.out.println();
                            anyIssued = true;
                        }
                    }
                    if (!anyIssued) {
                        System.out.println("No issue records found.");
                    }
                    break;

                case 10:
                    boolean anyAvailable = false;
                    for (Book b : library.getBooks()) {
                        if (b != null && b.getAvailableQuantity() > 0) {
                            b.displayBookDetails();
                            System.out.println();
                            anyAvailable = true;
                        }
                    }
                    if (!anyAvailable) {
                        System.out.println("No available books right now.");
                    }
                    break;

                case 11:
                    System.out.print("Enter Student ID: ");
                    int filterStudentId = sc.nextInt();
                    boolean studentHasIssued = false;
                    for (IssueRecord r : issueRecords) {
                        if (r != null && r.getStudentId() == filterStudentId) {
                            r.displayIssueDetails();
                            System.out.println();
                            studentHasIssued = true;
                        }
                    }
                    if (!studentHasIssued) {
                        System.out.println("No issued books found for this student.");
                    }
                    break;

                case 12:
                    System.out.print("Enter Current Day: ");
                    int currentDay = sc.nextInt();
                    boolean anyFine = false;
                    for (IssueRecord r : issueRecords) {
                        if (r != null && !r.isReturnStatus()) {
                            int lateDays = currentDay - r.getDueDate();
                            if (lateDays > 0) {
                                LibraryUser studentUser = new StudentUser(r.getStudentId(), "Student");
                                double pendingFine = studentUser.calculateFine(lateDays);
                                System.out.println("Issue ID: " + r.getIssueId() + " | Student ID: " + r.getStudentId()
                                        + " | Late Days: " + lateDays + " | Pending Fine: Rs." + pendingFine);
                                anyFine = true;
                            }
                        }
                    }
                    if (!anyFine) {
                        System.out.println("No pending fines.");
                    }
                    break;

                case 13:
                    System.out.println("Exiting Library Management System. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number from 1 to 13.");
            }
        } while (choice != 13);

        sc.close();
    }
}
