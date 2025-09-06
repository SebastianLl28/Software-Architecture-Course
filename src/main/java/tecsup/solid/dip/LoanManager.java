package tecsup.solid.dip;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import tecsup.solid.lsp.Notifier;
import tecsup.solid.lsp.SMSNotifier;
import tecsup.solid.ocp.FineCalculator;
import tecsup.solid.ocp.StandardFine;
import tecsup.solid.ocp.StudentFine;
import tecsup.solid.srp.Book;
import tecsup.solid.srp.Loan;
import tecsup.solid.srp.User;

public class LoanManager {

  private final FineCalculator fineCalculator;
  private final Notifier notifier;
  private final List<Loan> loans = new ArrayList<>();

  public LoanManager(StandardFine fineCalculator, Notifier notifier) {
    this.fineCalculator = fineCalculator;
    this.notifier = notifier;
  }

  public LoanManager(Notifier notifier, StandardFine fineCalculator) {
    this.fineCalculator = fineCalculator;
    this.notifier = notifier;
  }

  public LoanManager(StudentFine studentFine, SMSNotifier smsNotifier) {
    this.fineCalculator = studentFine;
    this.notifier = smsNotifier;
  }

  public Loan makeLoan(Book book, User user) {
    if (!book.getAvailable()) {
      System.out.println("❌ The book '" + book.getTitle() + "' is not available");
      return null;
    }
    book.setAvailable(false);
    Loan loan = new Loan(book, user);
    loans.add(loan);

    String dateStr = loan.getDueDate().format(DateTimeFormatter.ISO_DATE);
    String message = "You borrowed '" + book.getTitle() + "'. Return date: " + dateStr;
    notifier.send(message, user.getName());

    System.out.println("✅ Loan created: '" + book.getTitle() + "' for " + user.getName());
    return loan;
  }

  public void returnBook(Loan loan) {
    if (loan.isReturned()) {                          // ← usa getter
      System.out.println("❌ This book has already been returned");
      return;
    }

    LocalDate today = LocalDate.now();
    if (today.isAfter(loan.getDueDate())) {
      long delayDays = ChronoUnit.DAYS.between(loan.getDueDate(), today);
      int fine = fineCalculator.calculate((int) delayDays);
      System.out.println("⚠️ Delay of " + delayDays + " days. Fine: $" + fine);
    } else {
      System.out.println("✅ Book returned on time");
    }

    loan.setReturned(true);                           // ← usa setter
    loan.getBook().setAvailable(true);
    System.out.println("📚 '" + loan.getBook().getTitle() + "' returned by " + loan.getUser().getName());
  }
}
