import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class AuthorizationService {

    private final AccountStorage storage;

    private static final int ITERATIONS = 210_000;
    private static final int KEY_LENGTH = 256;

    public AuthorizationService(AccountStorage storage) {
        this.storage = storage;
    }

    // Student registration
    public boolean registerStudent(
            String schoolId,
            String fullName,
            String email,
            String password) {

        if (!isValidInput(
                schoolId, fullName, email, password)) {
            return false;
        }

        if (storage.findAccount(schoolId) != null) {
            return false;
        }

        String salt = generateSalt();
        String hash = hashPassword(password, salt);

        User student = new User(
                schoolId,
                fullName,
                email,
                hash,
                salt,
                User.Role.STUDENT
        );

        return storage.addAccount(student);
    }

    // Administrator creates teacher accounts
    public boolean createTeacherAccount(
            User administrator,
            String schoolId,
            String fullName,
            String email,
            String password) {

        if (administrator == null ||
                administrator.getRole() != User.Role.ADMIN) {
            return false;
        }

        if (!isValidInput(
                schoolId, fullName, email, password)) {
            return false;
        }

        if (storage.findAccount(schoolId) != null) {
            return false;
        }

        String salt = generateSalt();
        String hash = hashPassword(password, salt);

        User teacher = new User(
                schoolId,
                fullName,
                email,
                hash,
                salt,
                User.Role.TEACHER
        );

        return storage.addAccount(teacher);
    }

    // Login
    public User login(String schoolId, String password) {

        if (schoolId == null || password == null) {
            return null;
        }

        User user = storage.findAccount(schoolId);

        if (user == null) {
            return null;
        }

        String enteredHash = hashPassword(
                password,
                user.getPasswordSalt()
        );

        if (MessageDigest.isEqual(
                enteredHash.getBytes(),
                user.getPasswordHash().getBytes())) {

            return user;
        }

        return null;
    }

    // Input validation
    private boolean isValidInput(
            String schoolId,
            String fullName,
            String email,
            String password) {

        return schoolId != null && !schoolId.isBlank()
                && fullName != null && !fullName.isBlank()
                && email != null && !email.isBlank()
                && password != null && password.length() >= 8;
    }

    // Generate a unique salt for each account
    private String generateSalt() {

        byte[] salt = new byte[16];

        new SecureRandom().nextBytes(salt);

        return Base64.getEncoder().encodeToString(salt);
    }

    // Convert password into a secure hash
    private String hashPassword(String password, String salt) {

        try {

            byte[] saltBytes =
                    Base64.getDecoder().decode(salt);

            PBEKeySpec spec = new PBEKeySpec(
                    password.toCharArray(),
                    saltBytes,
                    ITERATIONS,
                    KEY_LENGTH
            );

            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance(
                            "PBKDF2WithHmacSHA256"
                    );

            byte[] hash = factory.generateSecret(spec)
                    .getEncoded();

            spec.clearPassword();

            return Base64.getEncoder()
                    .encodeToString(hash);

        } catch (Exception e) {
            throw new IllegalStateException(
                    "Password hashing failed.", e
            );
        }
    }
    //THIS IS A TEMPORARY INITIAL ADMIN (Please record Garcia thanks please, please)
    public boolean createInitialAdmin(
            String schoolId,
            String fullName,
            String email,
            String password) {

        if (storage.getAccountCount() != 0) {
            return false;
        }

        if (!isValidInput(
                schoolId, fullName, email, password)) {
            return false;
        }

        String salt = generateSalt();
        String hash = hashPassword(password, salt);

        User admin = new User(
                schoolId,
                fullName,
                email,
                hash,
                salt,
                User.Role.ADMIN
        );

        return storage.addAccount(admin);
    }
}

/*Music Used while Coding
Mili - Tian Tian
Mili - City Blue (Loop two times)
Mili - Compass
Limbus Company - Gregor's Pass On
Limbus Company - Canto X Boss 5 Battle Theme 1
 */

/*Time Record
Session 1
    Start Time: 2:31 AM
    End Time: 4:54 AM
 */
