public class User {

    public enum Role {
        STUDENT,
        TEACHER,
        ADMIN
    }

    private final String schoolId;
    private final String fullName;
    private final String email;
    private final String passwordHash;
    private final String passwordSalt;
    private final Role role;

    public User(
            String schoolId,
            String fullName,
            String email,
            String passwordHash,
            String passwordSalt,
            Role role) {

        this.schoolId = schoolId;
        this.fullName = fullName;
        this.email = email;
        this.passwordHash = passwordHash;
        this.passwordSalt = passwordSalt;
        this.role = role;
    }

    public String getSchoolId() {
        return schoolId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getPasswordSalt() {
        return passwordSalt;
    }

    public Role getRole() {
        return role;
    }
}

/*
Will have to get back to this (Main function for everything)
 */