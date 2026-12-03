//This class is responsible for handling registration, login, and password handling.
//Joules' most loved service~.

//Import required packages
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.time.LocalDate;

public class AuthorizationService {
    //Constructor
    private final AccountStorage storage;

    //Password Hashing (My love)
        //Work factor (How many times the hashing is repeated)
    private static final int ITERATIONS= 210_000;
        //Output size (The length of the derived key, in bits. So, 256 bits = 32 bytes.)
    private static final int KEY_LENGTH = 256;
    //Help I forgot
    public AuthorizationService(AccountStorage storage) {
        this.storage = storage;
    }

    //Student registration
    public boolean registerStudent(
            String schoolId,
            String firstName,
            String middleName,
            String lastName,
            String extensionName,
            LocalDate birthDate,
            String email,
            String password) {
        //Validity Check
        if (!isValidInput(
                schoolId,
                firstName,
                lastName,
                email,
                password)
                || birthDate == null) {
            return false;
        }

        //Duplicate Check
        if (storage.findAccount(schoolId) != null) {
            return false;
        }

        //Storing salt and hash, because who wants to get hacked offline?.
        String salt = generateSalt();
        String hash = hashPassword(password, salt);

        //Declares new Student
        User student = new User(
                schoolId,
                firstName,
                middleName,
                lastName,
                extensionName,
                birthDate,
                email,
                hash,
                salt,
                User.Role.STUDENT
        );
        //Requests storage to save account
        return storage.addAccount(student);
    }

    //Administrator creates teacher accounts
    public boolean createTeacherAccount(
            User administrator,
            String schoolId,
            String fullName,
            String email,
            String password) {
        //Admin null check
        if (administrator == null ||
                administrator.getRole() != User.Role.ADMIN) {
            return false;
        }
        //Valid Input check
        if (!isValidInput(
                schoolId, fullName, email, password)) {
            return false;
        }
        //Teacher duplicate account check
        if (storage.findAccount(schoolId) != null) {
            return false;
        }
        //Salt and Hash
        String salt = generateSalt();
        String hash = hashPassword(password, salt);
        //Teacher Information
        User teacher = new User(
                schoolId,
                fullName,
                "",
                "",
                "",
                null,
                email,
                hash,
                salt,
                User.Role.TEACHER
        );
        //Requests Account storage
        return storage.addAccount(teacher);
    }

    // Login
    public User login(String schoolId, String password) {
        //null check
        if (schoolId == null || password == null) {
            return null;
        }
        //Find user in storage
        User user = storage.findAccount(schoolId);
        //User null check
        if (user == null) {
            return null;
        }
        //Password
        String enteredHash = hashPassword(
                password,
                user.getPasswordSalt()
        );
        //Password
        if (MessageDigest.isEqual(
                enteredHash.getBytes(),
                user.getPasswordHash().getBytes())) {
            return user;
        }
        return null;
    }

    //Input validation
    private boolean isValidInput(
            String schoolId,
            String fullName,
            String email,
            String password) {
        //
        return schoolId != null && !schoolId.isBlank()
                && fullName != null && !fullName.isBlank()
                && email != null && !email.isBlank()
                && password != null && password.length() >= 8;
    }
    //method overloading
    //Student Input Validation
    private boolean isValidInput(
            String schoolId,
            String firstName,
            String lastName,
            String email,
            String password) {

        return schoolId != null && !schoolId.isBlank()
                && firstName != null && !firstName.isBlank()
                && lastName != null && !lastName.isBlank()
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
            //Algorithm used
            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance(
                            "PBKDF2WithHmacSHA256"
                    );
            //Hash encoding
            byte[] hash = factory.generateSecret(spec)
                    .getEncoded();

            spec.clearPassword();

            return Base64.getEncoder()
                    .encodeToString(hash);
        //Exception catch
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
                "",
                "",
                "",
                null,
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
[𝑷𝒍𝒂𝒚𝒍𝒊𝒔𝒕] "Let's Keep Living" | Project Moon 10th Anniversary Concert Playlist
 */

/*Time Record
Session 1
    Start Time: 2:31 AM
    CORRECTION IT IS ACTUALLY: 12:31 AM, I AM JUST THAT DEDICATED TO THIS SERVICE
    End Time: 4:54 AM
Session 2
    Start Time: 11:08 PM
    End Time: 4:00 something PM
Session 3
    Start Time: 10:07 PM
    End Time: 4:37 AM
 */
