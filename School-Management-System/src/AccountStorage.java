public class AccountStorage {

    private static final int MAX_ACCOUNTS = 200;

    private final User[] accounts =
            new User[MAX_ACCOUNTS];

    private int accountCount = 0;

    public boolean addAccount(User user) {

        if (accountCount >= MAX_ACCOUNTS) {
            return false;
        }

        if (findAccount(user.getSchoolId()) != null) {
            return false;
        }

        accounts[accountCount] = user;
        accountCount++;

        return true;
    }

    public User findAccount(String schoolId) {

        for (int i = 0; i < accountCount; i++) {

            if (accounts[i].getSchoolId()
                    .equalsIgnoreCase(schoolId)) {

                return accounts[i];
            }
        }

        return null;
    }

    public int getAccountCount() {
        return accountCount;
    }
}

/*
Ez (Joules)
 */