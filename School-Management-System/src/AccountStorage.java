/*
This class is responsible for holding accounts in misery and memory.
 */
public class AccountStorage {
    //Max Account sets
    private static final int MAX_ACCOUNTS = 200;
    //Array that holds the number of "MAX_ACCOUNTS" User objects
    private final User[] accounts = new User[MAX_ACCOUNTS];
    //Tracks accounts added
    private int accountCount = 0;

    //Add account function
    public boolean addAccount(User user) {
        //Validation Check (Null or Blank input fields)
        if (user == null || user.getSchoolId() == null || user.getSchoolId().isBlank()) {
            return false;
        }
        //Overflow detect
        if (accountCount >= MAX_ACCOUNTS) {
            return false;
        }
        //Check for duplicate school ID
        if (findAccount(user.getSchoolId()) != null) {
            return false;
        }
        //Create Account
        accounts[accountCount] = user;
        accountCount++;
        return true;
    }
    //Find account function
    public User findAccount(String schoolId) {
        //Null check
        if (schoolId == null || schoolId.isBlank()) {
            return null;
        }
        //Loop to check occupied slots
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].getSchoolId().equalsIgnoreCase(schoolId)) {
                //Returns matching User object
                return accounts[i];
            }
        }
        //Return null (Add account function uses this!)
        return null;
    }
    //Account count function
    public int getAccountCount() {
        return accountCount;
    }
}

/*
Changes:
November 29: Initial AccountStorage File
November 30: Updated Create Account, Find Account function with validity checks.
 */