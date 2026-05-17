package intranet.auth;

import intranet.storage.UniversityData;
import intranet.users.User;

import java.util.Optional;

public class AuthenticationService extends ObservableService {
    private static final AuthenticationService INSTANCE = new AuthenticationService();

    private User currentUser;

    private AuthenticationService() {
    }

    public static AuthenticationService getInstance() {
        return INSTANCE;
    }

    public User login(String username, String password, UniversityData data) {
        Optional<User> match = data.getUsers().stream()
                .filter(user -> user.getUsername().equalsIgnoreCase(username))
                .filter(user -> user.passwordMatches(password))
                .findFirst();
        currentUser = match.orElse(null);
        if (currentUser != null) {
            notifyObservers("LOGIN", currentUser);
        }
        return currentUser;
    }

    public void logout() {
        if (currentUser != null) {
            notifyObservers("LOGOUT", currentUser);
        }
        currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }
}
