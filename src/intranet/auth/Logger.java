package intranet.auth;

import intranet.users.User;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

public class Logger implements ActionObserver {
    private final List<String> logs;

    public Logger(List<String> logs) {
        this.logs = logs;
    }

    @Override
    public void onAction(String action, User user) {
        String username = user == null ? "SYSTEM" : user.getUsername();
        logs.add(LocalDateTime.now() + " | " + username + " | " + action);
    }

    public List<String> getLogs() {
        return Collections.unmodifiableList(logs);
    }
}
