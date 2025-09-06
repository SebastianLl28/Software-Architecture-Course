package tecsup.solid.srp;

import java.time.LocalDate;

public class Loan {
  private final Book book;
  private final User user;
  private LocalDate dueDate;
  private boolean returned;

  public Loan(Book book, User user) {
    this.book = book;
    this.user = user;
    this.dueDate = LocalDate.now().plusDays(7);
    this.returned = false;
  }

  public Book getBook() { return book; }
  public User getUser() { return user; }
  public LocalDate getDueDate() { return dueDate; }
  public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

  public boolean isReturned() { return returned; }
  public void setReturned(boolean returned) { this.returned = returned; }
}
