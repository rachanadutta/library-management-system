public class Book {
    private int id;
    private String name;
    private String author;
    private int quantity;
    public Book(int id, String name, String author, int quantity) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.quantity = quantity;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getAuthor() {
        return author;
    }
    public int getQuantity() {
        return quantity;
    }
    public void display() {
        System.out.println("Book ID: " + id);
        System.out.println("Book Name: " + name);
        System.out.println("Author: " + author);
        System.out.println("Quantity: " + quantity);
    }
    public boolean isAvailable(){
        if(quantity>0)return true;
        else{
            return false;
        }
    }
    public void increaseQuantity(){
        quantity++;
    }
    public void decreaseQuantity(){
        if(quantity>0){
            quantity--;
        }
    }
}
