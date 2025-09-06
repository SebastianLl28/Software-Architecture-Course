package tecsup.solid.lsp;


public class EmailNotifier implements Notifier {

  @Override
  public boolean send(String message, String recipient) {
    System.out.println("📧 Email to " + recipient + ": " + message);
    return true;
  }

}

