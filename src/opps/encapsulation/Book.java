package opps.encapsulation;

public class Book {
    private String title;
    private String author;
    private boolean isAvailable;

    Book(String title, String author,boolean isAvailable){
        this.author = author;
        this.title = title;
        this.isAvailable = isAvailable;
    }
    public void borrowBook(){
        System.out.println(isAvailable);

    }
    public void returnBook(){
        System.out.println(isAvailable);
    }

    public static void main(String[] args) {
        Book b1 = new Book("Useless","bob",false);
b1.borrowBook();
b1.returnBook();

        Book b2 = new Book("Heis","okcop",true);
b2.returnBook();
    }
}