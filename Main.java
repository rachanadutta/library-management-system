import java.util.*;
public class Main {
    static Library library = new Library();
static Librarian librarian = new Librarian(1, "Alice");
static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        // Example usage of the library management system
        System.out.println("Welcome to the Library Management System!");
    
        mainMenu();
    }
    public static void mainMenu(){
        System.out.println("Select user type:");
        System.out.println("1. Librarian");
        System.out.println("2. Student");
        System.out.println("3. Exit");
        System.out.println();
        System.out.println("Enter your choice:");
        int choice = scanner.nextInt();
        switch(choice){
            case 1:
                librarianMenu();
                break;
            case 2:
                studentMenu();
                break;
            case 3:
                System.out.println("Exiting the system. Goodbye!");
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
                mainMenu();
        }
    }
    public static void librarianMenu(){
        System.out.println("Librarian Menu:");
        System.out.println("1. Add Book");
        System.out.println("2. Remove Book");
        System.out.println("3. Add Student");
        System.out.println("4. Remove Student");
        System.out.println("5. Display Books");
        System.out.println("6. Display Students");
        System.out.println("7. Back to Main Menu");
        System.out.println();
       
        System.out.println("Enter your choice:");
        int choice = scanner.nextInt();
        scanner.nextLine();
        switch(choice){
            case 1:
                System.out.println("Enter book id:");
                int bookId=scanner.nextInt();
                scanner.nextLine();
                System.out.println("Enter book name:");
                String bookName=scanner.nextLine();
                System.out.println("Enter book author:");
                String bookAuthor=scanner.nextLine();
                System.out.println("Enter book quantity: ");
                int quantity=scanner.nextInt();
                scanner.nextLine();
                Book book1=new Book(bookId, bookName, bookAuthor, quantity);
                librarian.addBook(library, book1);
                System.out.println("Book added successfully.");
                librarianMenu();
                break;
            case 2:
                System.out.println("Enter book id:");
                int id = scanner.nextInt();
                Book book = library.findBookById(id);
                librarian.removeBook(library, book);
                System.out.println("Book removed successfully.");
                librarianMenu();
                break;
            case 3:
                // Code to add student
                System.out.println("Enter student id:");
                int studentId = scanner.nextInt();
                scanner.nextLine(); 
                System.out.println("Enter student name:");
                String studentName = scanner.nextLine();
                System.out.println("Enter student department:");
                String department = scanner.nextLine();
                Student student = new Student(studentId, studentName, department);
                librarian.addStudent(library, student);
                System.out.println("Student added successfully.");
                librarianMenu();
                break;
            case 4:
                // Code to remove student
                System.out.println("Enter student id:");
                int id1 = scanner.nextInt();
                Student s = library.findStudentById(id1);
                librarian.removeStudent(library, s);
                System.out.println("Student removed successfully.");
                librarianMenu();
                break;
            case 5:
                // Code to display books
                librarian.displayBooks(library);
                librarianMenu();
                break;
            case 6:
                // Code to display students
                librarian.displayStudents(library);
                librarianMenu();
                break;
            case 7:
                mainMenu();
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
                librarianMenu();
         }
         
    }
    public static void studentMenu(){
        System.out.println("Student Menu:");
        System.out.println("1. Register");
        System.out.println("2. View Books");
        System.out.println("3. Issue Book");
        System.out.println("4. Return Book");
        System.out.println("5. Back to Main Menu");
        System.out.println();
        System.out.println("Enter your choice:");
        int choice = scanner.nextInt();
        switch(choice){
            case 1:
                System.out.println("Enter student id:");
                int studentId = scanner.nextInt();
                scanner.nextLine(); 
                System.out.println("Enter student name:");
                String studentName = scanner.nextLine();
                System.out.println("Enter student department:");
                String department = scanner.nextLine();
                Student student = new Student(studentId, studentName, department);
                librarian.addStudent(library, student);
                System.out.println("Student added successfully.");
                studentMenu();
                break;
            case 2:
                librarian.displayBooks(library);
                studentMenu();
                break;
            case 3:
                // Code to issue book
                System.out.println("Enter student id:");
                int studentId1 = scanner.nextInt();
                Student student1 = library.findStudentById(studentId1);
                if(student1 == null){
                    System.out.println("Student not found.");
                    break;
                }
                System.out.println("Enter book id:");
                int bookId = scanner.nextInt();
                Book book = library.findBookById(bookId);
                librarian.issueBook(library, student1, book);
                studentMenu();
                break;
            case 4:
                // Code to return book
                System.out.println("Enter student id:");
                int id1 = scanner.nextInt();
                Student s = library.findStudentById(id1);
                if(s == null){
                    System.out.println("Student not found.");
                    break;
                }
                System.out.println("Enter book id:");
                int bId = scanner.nextInt();
                Book b = library.findBookById(bId);
                librarian.returnBook(library, s, b);
                studentMenu();
                break;
            case 5:
                mainMenu();
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
                studentMenu();
         }
     }
     
}
