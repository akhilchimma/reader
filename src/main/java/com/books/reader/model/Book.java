package reader.src.main.java.com.books.reader.model;

public class Book {
    public long bookId;
    public String author;

    public Book() {}

    public long getBookId(){
        return bookId;
    }
    public String getAuthor(){
        return author;
    }
    public void setBookId(long bookId){
        this.bookId = bookId;
    }
    public void setAuthor(String author){
        this.author = author;
    }
}
