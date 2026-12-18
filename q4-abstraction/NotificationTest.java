//Name: Bondam Christopher Kweku | ID: 22455820 | Question 4

public class NotificationTest {
    public static void main(String[] args) {
        System.out.println("===== TESTING NOTIFICATIONS =====\n");

        NotificationService service = new NotificationService();

        // Add at least one of each type
        service.add(new SmsNotification("0241234567", "Hello from assignment"));
        service.add(new EmailNotification("user@example.com", "This is a test email"));
        service.add(new PushNotification("tok_1234567890ab", "Push notification"));

        // Add an SMS longer than 160 characters
        String longMessage = "This is a very long message that is definitely longer than 160 characters. " +
                "It goes on and on and on to test the cost calculation for messages that " +
                "need to be split into multiple chunks. Here we go!";
        service.add(new SmsNotification("0249876543", longMessage));

        // Add invalid recipients
        service.add(new SmsNotification("123", "Invalid phone"));
        service.add(new EmailNotification("notanemail", "Invalid email"));
        service.add(new PushNotification("invalid_token", "Invalid token"));

        System.out.println("===== SENDING ALL =====");
        double totalCost = service.sendAll();
        System.out.println("\nTotal cost: GHS " + String.format("%.2f", totalCost));

        System.out.println("\n===== SCHEDULING =====");
        service.scheduleAll("2026-12-25 10:00");

        System.out.println("\n===== TRY ABSTRACT INSTANTIATION =====");
        try {
            Notification n = new Notification("test", "test") {
                @Override
                public String getChannel() { return ""; }
                @Override
                public boolean isValidRecipient() { return false; }
                @Override
                public double getCost() { return 0; }
            };
        } catch (Exception e) {
            System.out.println("Cannot instantiate abstract class: " + e.getMessage());
        }
    }
}