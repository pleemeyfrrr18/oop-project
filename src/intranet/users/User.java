package intranet.users;

import intranet.factory.UserType;

import java.io.Serializable;
import java.util.Objects;

public abstract class User implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private final String username;
    private String password;
    private final String fullName;
    private final String school;

    protected User(int id, String username, String password, String fullName, String school) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.school = school;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public boolean passwordMatches(String rawPassword) {
        return Objects.equals(password, rawPassword);
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public String getSchool() {
        return school;
    }

    public abstract UserType getUserType();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof User other)) {
            return false;
        }
        return id == other.id && Objects.equals(username, other.username);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, username);
    }

    @Override
    public String toString() {
        return "%s{id=%d, username='%s', fullName='%s', school='%s'}"
                .formatted(getClass().getSimpleName(), id, username, fullName, school);
    }
}
