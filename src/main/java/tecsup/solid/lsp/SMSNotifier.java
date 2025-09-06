package tecsup.solid.lsp;


public class SMSNotifier implements Notifier {

  @Override
  public boolean send(String message, String recipient) {
    System.out.println("📱 SMS to " + recipient + ": " + message);
    return true;
  }
}
