// Name: Antwi Silas
// Student ID: 22450666
// Question 4


public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // Valid email
        service.add(new EmailNotification("silas@example.com",
                "Your Question 4 assignment has been received."));

        // Valid SMS
        service.add(new SmsNotification("0241234567",
                "Lecture starts at 8 am."));

        // Valid push (token starts with tok_ and has at least 12 characters)
        service.add(new PushNotification("tok_abc123456",
                "You have a new message."));

        // Invalid recipient (no @ or dot)
        service.add(new EmailNotification("silas.example",
                "This email should fail."));

        // SMS longer than 160 characters (200 characters)
        String longMessage = "Reminder: ".repeat(20);
        service.add(new SmsNotification("0551234567", longMessage));

        System.out.println("--- Sending notifications ---");
        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        System.out.println("--- Scheduling notifications ---");
        service.scheduleAll("2027-01-05 09:00");
    }
}