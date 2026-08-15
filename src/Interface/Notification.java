package Interface;

import Model.User;

public interface Notification {

     void  sendMessage(String message, User user);
}
