public class Book{
    private String bookId;
    private String title;
    private String author;
    private int year;
    private boolean borrowed;

    public Book(String bookId, String title, String author, int year){
        this. bookId = bookId;
        this.title = title;
        this.author = author;
        this .year = year;
        this.borrowed = false;
    }
    public String getBookId(){
        return bookId;
    }
    public String getTitle(){
        return title;
    }
    public boolean isBorrowed(){
        return borrowed;
    }
    public void borrowBook(){
        borrowed = true;
    }

    public void displayBook(){
        System.out.println("Book ID:" + bookId);
        System.out.println("Title:" + title);
        System.out.println("Author:" + author);
        System.out.println("Year Published:" + year);
        System .out.println("Status:" +(borrowed ? "Borrowed" : "Available"));
        System.out.println("-------------------------");
    }

}

    
   
