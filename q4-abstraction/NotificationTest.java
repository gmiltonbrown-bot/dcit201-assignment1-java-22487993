// Name: George Gbagba | Student ID: 22487993 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longMessage = "Lecture has been moved to the JQB auditorium. "
                + "Please arrive ten minutes early and bring your student ID. "
                + "The notice has deliberately been extended beyond 160 characters "
                + "so that it demonstrates SMS charging by 160-character blocks.";

        service.add(new SmsNotification("0241234567", longMessage));
        service.add(new EmailNotification("student@ug.edu.gh", "Grades are ready."));
        service.add(new PushNotification("tok_device12345", "New exam timetable."));
        service.add(new SmsNotification("123", "Invalid SMS recipient."));
        service.add(new PushNotification("bad-token", "Invalid push recipient."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2026-12-28 09:00");
    }
}
