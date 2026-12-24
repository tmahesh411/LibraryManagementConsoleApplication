public class Library {

    private String libraryName;
    private Book[] books;
    private Student[] students;

    public Library(String libraryName, int bSize, int sSize) {
        this.libraryName = libraryName;
        books = new Book[bSize];
        students = new Student[sSize];
    }

    public Book[] getBooks() {
        return books;
    }

    public Student[] getStudents() {
        return students;
    }

    public void addBook(Book b) {
        for (int i = 0; i < books.length; i++) {
            if (books[i] == null) {
                books[i] = b;
                System.out.println("Book added in " + libraryName);
                return;
            }
        }
        System.out.println("Book array is full!");
    }

    public void addStudent(Student s) {
        for (int i = 0; i < students.length; i++) {
            if (students[i] == null) {
                students[i] = s;
                System.out.println("Student registered!");
                return;
            }
        }
        System.out.println("Student array is full!");
    }

    public void displayAllBooks() {
        int count = 0;
        for (int i = 0; i < books.length; i++) {
            if (books[i] != null) {
                System.out.println("--------------------");
                books[i].displayBookDetails();
                count++;
            }
        }
        if (count == 0) {
            System.out.println("No books added yet.");
        }
    }

    public void displayAllStudents() {
        int count = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                System.out.println("--------------------");
                students[i].displayStudentDetails();
                count++;
            }
        }
        if (count == 0) {
            System.out.println("No students registered yet.");
        }
    }
}
