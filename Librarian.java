class Librarian extends Person {
    public Librarian(int id, String name){
        super(id,name);
    }    
    @Override
    public void display() {
        System.out.println("Librarian Details:");
        super.display();
    }
    public void addBook(Library library, Book book){
        library.addBook(book);
    }
    public void removeBook(Library library, Book book){
        library.removeBook(book);
    }
    public void addStudent(Library library, Student student){
        library.addStudent(student);
    }
    public void removeStudent(Library library, Student student){
        library.removeStudent(student);
    }
    public void displayBooks(Library library){
        library.displayBooks();
    }
    public void displayStudents(Library library){
        library.displayStudents();
    }
    public void issueBook(Library library, Student student, Book book){
        library.issueBook(student, book);
    }
    public void returnBook(Library library, Student student, Book book){
        library.returnBook(student, book);
    }
}
