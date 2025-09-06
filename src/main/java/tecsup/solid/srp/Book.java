package tecsup.solid.srp;

public class Book {

  private String title;
  private String author;
  private String isbn;
  private Boolean available = true;

  public Book() {
  }

  public Book(String title) {
    this.title = title;
  }

  public Book(String title, String author, String isbn, Boolean available) {
    this.title = title;
    this.author = author;
    this.isbn = isbn;
    this.available = available;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getAuthor() {
    return author;
  }

  public void setAuthor(String author) {
    this.author = author;
  }

  public String getIsbn() {
    return isbn;
  }

  public void setIsbn(String isbn) {
    this.isbn = isbn;
  }

  public Boolean getAvailable() {
    return available;
  }

  public void setAvailable(Boolean available) {
    this.available = available;
  }
}
