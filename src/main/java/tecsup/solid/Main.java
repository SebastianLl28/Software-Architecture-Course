package tecsup.solid;

import java.time.LocalDate;
import tecsup.solid.dip.LoanManager;
import tecsup.solid.lsp.EmailNotifier;
import tecsup.solid.lsp.SMSNotifier;
import tecsup.solid.ocp.StandardFine;
import tecsup.solid.ocp.StudentFine;
import tecsup.solid.srp.Book;
import tecsup.solid.srp.Loan;
import tecsup.solid.srp.User;
public class Main {
  public static void main(String[] args) {
    System.out.println("🏛️  LIBRARY SYSTEM - SOLID PRINCIPLES");
    System.out.println("=".repeat(50));

    // Create books
    Book book1 = new Book("1984");
    Book book2 = new Book("One Hundred Years of Solitude");

    // Create users
    User user1 = new User("Ana Garcia");
    User user2 = new User("Carlos Lopez");

    // Create managers with different configurations
    System.out.println("\n📋 MANAGER FOR REGULAR USERS:");
    LoanManager regularManager = new LoanManager(
        new StandardFine(),      // $10 per day
        new EmailNotifier()      // notify via email
    );

    System.out.println("\n📋 MANAGER FOR STUDENTS:");
    LoanManager studentManager = new LoanManager(
        new StudentFine(),       // $5 per day
        new SMSNotifier()        // notify via SMS
    );

    // Perform loans
    System.out.println("\n🔄 PERFORMING LOANS:");
    Loan loan1 = regularManager.makeLoan(book1, user1);
    Loan loan2 = studentManager.makeLoan(book2, user2);

    // Simulate late return
    System.out.println("\n📅 SIMULATING LATE RETURN:");
    loan1.setDueDate(LocalDate.now().minusDays(3)); // simulate 3 days delay
    regularManager.returnBook(loan1);

    // On-time return
    System.out.println("\n📅 ON-TIME RETURN:");
    studentManager.returnBook(loan2);
  }
}
