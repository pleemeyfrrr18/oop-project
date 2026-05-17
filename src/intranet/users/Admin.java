package intranet.users;

import intranet.factory.UserType;
import intranet.storage.UniversityData;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Admin extends User {
    private static final long serialVersionUID = 1L;

    private final List<String> permissions = new ArrayList<>();

    public Admin(int id, String username, String password, String fullName, String school) {
        super(id, username, password, fullName, school);
    }

    public void addPermission(String permission) {
        permissions.add(permission);
    }

    public List<String> getPermissions() {
        return Collections.unmodifiableList(permissions);
    }

    public void addUser(UniversityData data, User user) {
        data.addUser(user);
    }

    public void removeUser(UniversityData data, User user) {
        data.removeUser(user);
    }

    public List<String> viewLogs(UniversityData data) {
        return data.getLogs();
    }

    @Override
    public UserType getUserType() {
        return UserType.ADMIN;
    }
}
