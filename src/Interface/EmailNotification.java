package Interface;

import Model.User;

public class EmailNotification implements Notification {
    @Override
    public void sendMessage(String message, User user) {
        System.out.println("Send Email to User " + message + " :" + user);
    }
}
