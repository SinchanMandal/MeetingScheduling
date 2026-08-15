package Strategy;

import Interface.EmailNotification;
import Interface.Notification;
import Model.NotificationMethod;

public class NotificationStrategy {
    public Notification notification;

    public Notification getNotification(NotificationMethod method) {
        if (method == NotificationMethod.EMAIl)
            notification = new EmailNotification();

        return notification;

    }
}
