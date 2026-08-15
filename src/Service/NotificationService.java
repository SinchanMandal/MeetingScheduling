package Service;

import Interface.Notification;
import Model.NotificationMethod;
import Model.User;
import Strategy.NotificationStrategy;

public class NotificationService {
    private final Notification notification;

    public NotificationService(NotificationMethod method) {
        NotificationStrategy strategy = new NotificationStrategy();
        this.notification = strategy.getNotification(method);
    }

    public void sendMessage(String message, User user) {
        notification.sendMessage(message, user);
    }
}
