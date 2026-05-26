import java.util.*;
public class Library implements LibraryOperations {
    private List<Book> books;
    private List<Student> students;
    private Map<Student,List<Book>> issuedBooks;
    public Library(){
        this.books=new ArrayList<>();
        this.students=new ArrayList<>();
        this.issuedBooks=new HashMap<>();
    }
    public void addBook(Book book){
        books.add(book);
    }
    public void removeBook(Book book){
        books.remove(book);
    }
    public void addStudent(Student student){
        students.add(student);
    }
    public void removeStudent(Student student){
        students.remove(student);
    }
    public void displayBooks(){
        System.out.println("Books in the Library:");
        for(Book book:books){
            book.display();
            System.out.println();
        }
    }
    public void displayStudents(){
        System.out.println("Students in the Library:");
        int i=0;
        for(Student student:students){
            System.out.println("Student " + (++i) + ":");
            student.display();
            System.out.println();
        }
    }
    public Book findBookById(int id){
        for(Book book:books){
            if(book.getId()==id){
                return book;
            }
        }
        return null;
    }
    public Book findBookByName(String name){
        for(Book book:books){
            if(book.getName().equalsIgnoreCase(name)){
                return book;
            }
        }
        return null;
    }
    public List<Book> findBookByAuthor(String author){
        List<Book> list=new ArrayList<>();
        for(Book book:books){
            if(book.getAuthor().equalsIgnoreCase(author)){
                list.add(book);
            }
        }
        return list.isEmpty() ? null : list;
    }
     public Student findStudentById(int id){
        for(Student student:students){
            if(student.getId()==id){
                return student;
            }
        }
        return null;
    }
    public Student findStudentByName(String name){
        for(Student student:students){
            if(student.getName().equalsIgnoreCase(name)){
                return student;
            }
        }
        return null;
    }

    @Override
    public void issueBook(Student student, Book book) {
        if(student == null){
             System.out.println("Student not found.");
        }

        else if(book == null){
            System.out.println("Book not found.");
        }

        else if(!students.contains(student)){
            System.out.println("Student is not registered in library.");
        }

        else if(!books.contains(book)){
            System.out.println("Book does not exist in library.");
        }

        else if(!book.isAvailable()){
            System.out.println("Book is currently unavailable.");
        }

        else if(issuedBooks.getOrDefault(student, new ArrayList<>()).contains(book)){
            System.out.println("Student already has this book issued.");
        }

        else if(issuedBooks.getOrDefault(student, new ArrayList<>()).size() >= 3){
            System.out.println("Student cannot issue more than 3 books.");
        }

        else{
            book.decreaseQuantity();

            issuedBooks.putIfAbsent(student, new ArrayList<>());

            issuedBooks.get(student).add(book);
            System.out.println("Issuing book '" + book.getName() + "' to student " + student.getName());

            System.out.println("Book issued successfully.");
        }
        
    }
    @Override
    public void returnBook(Student student, Book book) {
        if(student == null){
            System.out.println("Student not found.");
        }
        else if(book == null){
            System.out.println("Book not found.");
        }

        else if(!issuedBooks.containsKey(student)){
            System.out.println("No books issued to this student.");
        }

        else if(!issuedBooks.get(student).contains(book)){
            System.out.println("This book was not issued to the student.");
        }

        else{
            book.increaseQuantity();

            issuedBooks.get(student).remove(book);
            System.out.println("Returning book '" + book.getName() + "' from student " + student.getName());

            System.out.println("Book returned successfully.");
        }
       
    }
}
