//Name: Bondam Christopher Kweku | ID: 22455820 | Question 4

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String phone = getRecipient();
        return phone != null && phone.matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int length = getMessage().length();
        int chunks = (length + 159) / 160;
        return chunks * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS scheduled for " + dateTime;
    }
}
