import java.util.Scanner;

public class Library {

    // Arrays to store objects
    static Book[] books = new Book[100];
    static Student[] students = new Student[100];

    static int bookCount = 0;
    static int studentCount = 0;

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Add Book");
            System.out.println("2. Add Student");
            System.out.println("3. Search Book");
            System.out.println("4. Search Student");
            System.out.println("5. Borrow Book");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1: addBook(input); break;
                case 2: addStudent(input); break;
                case 3: searchBook(input); break;
                case 4: searchStudent(input); break;
                case 5: borrowBook(input); break;
                case 6: System.out.println("Exiting system..."); break;
                default: System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    // ================= ADD BOOK =================
    static void addBook(Scanner input) {

        System.out.print("Enter Book ID: ");
        String id = input.nextLine();

        // Prevent duplicate ID
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getBookId().equals(id)) {
                System.out.println("Book ID already exists!");
                return;
            }
        }

        System.out.print("Enter Title: ");
        String title = input.nextLine();

        System.out.print("Enter Author: ");
        String author = input.nextLine();

        System.out.print("Enter Year Published: ");
        int year = input.nextInt();
        input.nextLine();

        books[bookCount++] = new Book(id, title, author, year);
        System.out.println("Book added successfully.");
    }

    // ================= ADD STUDENT =================
    static void addStudent(Scanner input) {

        System.out.print("Enter Student ID: ");
        String id = input.nextLine();

        // Prevent duplicate student ID
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getStudentId().equals(id)) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = input.nextLine();

        System.out.print("Enter Year of Study: ");
        int year = input.nextInt();
        input.nextLine();

        students[studentCount++] = new Student(id, name, year);
        System.out.println("Student added successfully.");
    }

    // ================= SEARCH BOOK =================
    static void searchBook(Scanner input) {

        System.out.print("Enter Book ID or Title: ");
        String key = input.nextLine();

        for (int i = 0; i < bookCount; i++) {
            if (books[i].getBookId().equals(key) ||
                books[i].getTitle().equalsIgnoreCase(key)) {

                books[i].displayBook();
                return;
            }
        }

        System.out.println("Book not found.");
    }

    // ================= SEARCH STUDENT =================
    static void searchStudent(Scanner input) {

        System.out.print("Enter Student ID or Name: ");
        String key = input.nextLine();

        for (int i = 0; i < studentCount; i++) {
            if (students[i].getStudentId().equals(key) ||
                students[i].getName().equalsIgnoreCase(key)) {

                students[i].displayStudent();
                return;
            }
        }

        System.out.println("Student not found.");
    }

    // ================= BORROW BOOK =================
    static void borrowBook(Scanner input) {

        System.out.print("Enter Student ID: ");
        String studentId = input.nextLine();

        Student student = null;

        // Find student
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getStudentId().equals(studentId)) {
                student = students[i];
                break;
            }
        }

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        if (student.getBorrowedCount() >= 3) {
            System.out.println("Student cannot borrow more than 3 books.");
            return;
        }

        System.out.print("Enter Book ID: ");
        String bookId = input.nextLine();

        for (int i = 0; i < bookCount; i++) {
            if (books[i].getBookId().equals(bookId)) {

                if (books[i].isBorrowed()) {
                    System.out.println("Book already borrowed.");
                    return;
                }

                books[i].borrowBook();
                student.borrowBook();

                System.out.println("Book borrowed successfully.");
                return;
            }
        }

        System.out.println("Book not found.");
    }
}
