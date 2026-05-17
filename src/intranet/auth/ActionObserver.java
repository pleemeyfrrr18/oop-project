package intranet.auth;

import intranet.users.User;

public interface ActionObserver {
    void onAction(String action, User user);
}
