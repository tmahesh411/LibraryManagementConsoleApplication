import java.util.*;

public class TestLibrary {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library lib = new Library("College Library", 50, 50);
        IssueRecord[] records = new IssueRecord[50];
        int issueIdCount = 1;
        int ch = 0;

        while (ch != 13) {
            System.out.println();
            System.out.println("====================================");
            System.out.println("     LIBRARY MANAGEMENT SYSTEM");
            System.out.println("====================================");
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
            ch = sc.nextInt();

            switch (ch) {

                // Collect book details and create book object and add to the library 
                case 1:
                    System.out.print("Book Id: ");
                    int bId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Book Name: ");
                    String bName = sc.nextLine();
                    System.out.print("Author Name: ");
                    String aName = sc.nextLine();
                    System.out.print("Publisher Name: ");
                    String pName = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();

                    Book b = new Book(bId, bName, aName, pName, price, qty);
                    lib.addBook(b);
                    break;

                // Create Student Object 
                case 2:
                    System.out.print("Student Id: ");
                    int sId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Student Name: ");
                    String sName = sc.nextLine();
                    System.out.print("Branch: ");
                    String br = sc.nextLine();
                    System.out.print("Year: ");
                    int yr = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Mobile Number: ");
                    String mob = sc.nextLine();

                    Student s = new Student(sId, sName, br, yr, mob);
                    lib.addStudent(s);
                    break;

                case 3:
                    lib.displayAllBooks();
                    break;

                case 4:
                    lib.displayAllStudents();
                    break;
                // search book using its ID 
                case 5:
                    System.out.print("Enter Book Id: ");
                    int findBid = sc.nextInt();
                    Book[] allBooks = lib.getBooks();
                    int foundB = 0;
                    for (int i = 0; i < allBooks.length; i++) {
                        if (allBooks[i] != null && allBooks[i].getBookId() == findBid) {
                            allBooks[i].displayBookDetails();
                            foundB = 1;
                            break;
                        }
                    }
                    if (foundB == 0) {
                        System.out.println("Book not found.");
                    }
                    break;
                
                
                case 6:
                    System.out.print("Enter Student Id: ");
                    int findSid = sc.nextInt();
                    Student[] allStud = lib.getStudents();
                    int foundS = 0;
                    for (int i = 0; i < allStud.length; i++) {
                        if (allStud[i] != null && allStud[i].getStudentId() == findSid) {
                            allStud[i].displayStudentDetails();
                            foundS = 1;
                            break;
                        }
                    }
                    if (foundS == 0) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 7:
                    System.out.print("Enter Student Id: ");
                    int issSid = sc.nextInt();
                    System.out.print("Enter Book Id: ");
                    int issBid = sc.nextInt();
                    System.out.print("Enter Issue Day: ");
                    int issDay = sc.nextInt();
                    System.out.print("Enter Due Day: ");
                    int dueDay = sc.nextInt();

                    Student selS = null;
                    Student[] sList = lib.getStudents();
                    for (int i = 0; i < sList.length; i++) {
                        if (sList[i] != null && sList[i].getStudentId() == issSid) {
                            selS = sList[i];
                            break;
                        }
                    }

                    Book selB = null;
                    Book[] bList = lib.getBooks();
                    for (int i = 0; i < bList.length; i++) {
                        if (bList[i] != null && bList[i].getBookId() == issBid) {
                            selB = bList[i];
                            break;
                        }
                    }

                    IssueRecord ir = new IssueRecord();
                    IssueRecord saved = ir.issueBook(issueIdCount, selS, selB, issDay, dueDay);
                    if (saved != null) {
                        for (int i = 0; i < records.length; i++) {
                            if (records[i] == null) {
                                records[i] = saved;
                                issueIdCount++;
                                break;
                            }
                        }
                    }
                    break;

                case 8:
                    System.out.print("Enter Issue Id: ");
                    int retId = sc.nextInt();
                    IssueRecord retRec = null;
                    for (int i = 0; i < records.length; i++) {
                        if (records[i] != null && records[i].getIssueId() == retId) {
                            retRec = records[i];
                            break;
                        }
                    }

                    if (retRec == null) {
                        System.out.println("Issue record not found.");
                        break;
                    }

                    System.out.print("Enter Return Day: ");
                    int retDay = sc.nextInt();
                    System.out.print("User Type (1-Student, 2-Faculty): ");
                    int uType = sc.nextInt();

                    Student retS = null;
                    Student[] stArr = lib.getStudents();
                    for (int i = 0; i < stArr.length; i++) {
                        if (stArr[i] != null && stArr[i].getStudentId() == retRec.getStudentId()) {
                            retS = stArr[i];
                            break;
                        }
                    }

                    Book retB = null;
                    Book[] bkArr = lib.getBooks();
                    for (int i = 0; i < bkArr.length; i++) {
                        if (bkArr[i] != null && bkArr[i].getBookId() == retRec.getBookId()) {
                            retB = bkArr[i];
                            break;
                        }
                    }

                    LibraryUser user;
                    if (uType == 2) {
                        user = new FacultyUser(retS.getStudentId(), retS.getStudentName());
                    } else {
                        user = new StudentUser(retS.getStudentId(), retS.getStudentName());
                    }

                    retRec.returnBook(retS, retB, user, retDay);
                    break;

                case 9:
                    int c9 = 0;
                    for (int i = 0; i < records.length; i++) {
                        if (records[i] != null) {
                            System.out.println("--------------------");
                            records[i].displayIssueDetails();
                            c9++;
                        }
                    }
                    if (c9 == 0) {
                        System.out.println("No books issued yet.");
                    }
                    break;

                case 10:
                    Book[] availBooks = lib.getBooks();
                    int c10 = 0;
                    for (int i = 0; i < availBooks.length; i++) {
                        if (availBooks[i] != null && availBooks[i].getAvailableQuantity() > 0) {
                            System.out.println("--------------------");
                            availBooks[i].displayBookDetails();
                            c10++;
                        }
                    }
                    if (c10 == 0) {
                        System.out.println("No books available.");
                    }
                    break;

                case 11:
                    System.out.print("Enter Student Id: ");
                    int stId = sc.nextInt();
                    int c11 = 0;
                    for (int i = 0; i < records.length; i++) {
                        if (records[i] != null && records[i].getStudentId() == stId) {
                            System.out.println("--------------------");
                            records[i].displayIssueDetails();
                            c11++;
                        }
                    }
                    if (c11 == 0) {
                        System.out.println("No issued books for this student.");
                    }
                    break;

                case 12:
                    System.out.print("Enter Current Day: ");
                    int curDay = sc.nextInt();

                    int c12 = 0;
                    for (int i = 0; i < records.length; i++) {

                        //check the record exists and book has been not return 
                        if (records[i] != null && records[i].isReturnStatus() == false) {
                            
                            // calculate overdue days 
                            int late = curDay - records[i].getDueDate();
                            if (late > 0) {

                                //create a studentuser object ref by the LibraryUser class (Polymorphism)
                                LibraryUser lu = new StudentUser(records[i].getStudentId(), "Student");
                                
                                // Calculate fine usin overriden calculateFine method
                                double fine = lu.calculateFine(late);
                                System.out.println("Issue Id: " + records[i].getIssueId()
                                        + "  Student Id: " + records[i].getStudentId()
                                        + "  Late Days: " + late
                                        + "  Fine: Rs." + fine);
                                c12++;
                            }
                        }
                    }
                    if (c12 == 0) {
                        System.out.println("No pending fine.");
                    }
                    break;

                case 13:
                    System.out.println("Thank you! Exiting...");
                    break;

                default:
                    System.out.println("Wrong choice! Please enter 1 to 13.");
            }
        }

        sc.close();
    }
}
