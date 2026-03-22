package loose;

public class UserService {
    NotificationService nf;
        public UserService(NotificationService nf)
        {
            this.nf=nf;
        }
        public void notifyUser(String message)
        {
            nf.send(message);
        }
}
