package tight;

public class UserService {
    NotificationService nf=new NotificationService();
    public void notifyUser(String message)
    {
        nf.send(message);
    }
}
