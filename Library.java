public class Library {
    private String libraryName;
    private Book[] books;
    private Student[] students;

    public Library(String libraryName, int maxBooks, int maxStudents) {
        this.libraryName = libraryName;
        this.books = new Book[maxBooks];
        this.students = new Student[maxStudents];
    }

    public Book[] getBooks() {
        return books;
    }

    public Student[] getStudents() {
        return students;
    }

    public void addBook(Book book) {
        for (int i = 0; i < books.length; i++) {
            if (books[i] == null) {
                books[i] = book;
                System.out.println("Book added to " + libraryName + ".");
                return;
            }
        }
        System.out.println("Library book storage is full.");
    }

    public void addStudent(Student student) {
        for (int i = 0; i < students.length; i++) {
            if (students[i] == null) {
                students[i] = student;
                System.out.println("Student registered in " + libraryName + ".");
                return;
            }
        }
        System.out.println("Library student storage is full.");
    }

    public void displayAllBooks() {
        boolean found = false;
        for (int i = 0; i < books.length; i++) {
            if (books[i] != null) {
                books[i].displayBookDetails();
                System.out.println();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books available.");
        }
    }

    public void displayAllStudents() {
        boolean found = false;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                students[i].displayStudentDetails();
                System.out.println();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No students registered.");
        }
    }
}
