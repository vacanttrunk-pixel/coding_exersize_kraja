package creational.contextual;

public class EmailSender implements Product {
    private final String from;
    public EmailSender(String from) { this.from = from; }
    @Override public void execute() { System.out.println("Sending email from " + from); }
}
