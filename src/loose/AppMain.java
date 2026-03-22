package loose;

public class AppMain {
    public static void main() {
        NotificationService nf=new EmailNotificationService();
        UserService us=new UserService(nf);
        us.notifyUser("Hello sir Email Sent");

        NotificationService nsms=new SMSNotificationService();
        UserService us1=new UserService(nsms);
        us1.notifyUser("Hello sir SMS Sent");
    }
}
