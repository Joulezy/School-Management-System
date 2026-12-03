/*
This class is responsible for handling account data and roles.
 */
import java.time.LocalDate;
public class User {
    public enum Role {
        STUDENT,
        TEACHER,
        ADMIN
    }
    private final String schoolId;
    private final String firstName;
    private final String middleName;
    private final String lastName;
    private final String extensionName;
    private final LocalDate birthDate;
    private final String email;
    private final String passwordHash;
    private final String passwordSalt;
    private final Role role;

    //Create User Object
    public User(
            String schoolId,
            String firstName,
            String middleName,
            String lastName,
            String extensionName,
            LocalDate birthDate,
            String email,
            String passwordHash,
            String passwordSalt,
            Role role) {
        //User information
        this.schoolId = schoolId;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.extensionName = extensionName;
        this.birthDate = birthDate;
        this.email = email;
        this.passwordHash = passwordHash;
        this.passwordSalt = passwordSalt;
        this.role = role;
    }
    //Getters
    public String getSchoolId() {return schoolId;}
    public String getFirstName() {return firstName;}
    public String getMiddleName() {return middleName;}
    public String getLastName() {return lastName;}
    public String getExtensionName() {return extensionName;}
    public LocalDate getBirthDate() {return birthDate;}
    public String getFullName() {
        return firstName + " " +
                (middleName == null || middleName.isBlank()
                        ? ""
                        : middleName + " ") +
                lastName +
                (extensionName == null || extensionName.isBlank()
                        ? ""
                        : " " + extensionName);
    }
    public String getEmail() {return email;}
    public String getPasswordHash() {return passwordHash;}
    public String getPasswordSalt() {return passwordSalt;}
    public Role getRole() {return role;}
}