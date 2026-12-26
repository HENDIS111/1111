import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.List;

/** Работа с паролями и поиск учетных записей. */
public class Auth {

    public static String generateSalt() {
        byte[] bytes = new byte[Constants.SALT_BYTES];
        new SecureRandom().nextBytes(bytes);
        return Base64.getEncoder().encodeToString(bytes);
    }

    public static String hashPassword(String password, String salt) {
        try {
            MessageDigest digest = MessageDigest.getInstance(Constants.HASH_ALGORITHM);
            byte[] hash = digest.digest((salt + password).getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    public static Account createAccount(String login, String password, int role) {
        String salt = generateSalt();
        return new Account(login, hashPassword(password, salt), salt, role);
    }

    public static boolean isPasswordCorrect(Account account, String password) {
        return account.getSaltedHashPassword().equals(hashPassword(password, account.getSalt()));
    }

    /** Индекс учетной записи по логину или -1. */
    public static int findAccountIndex(List<Account> accounts, String login) {
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getLogin().equals(login)) {
                return i;
            }
        }
        return -1;
    }

    public static boolean isLoginUnique(List<Account> accounts, String login) {
        return findAccountIndex(accounts, login) == -1;
    }

    /** Возвращает учетную запись при верных логине и пароле, иначе null. */
    public static Account checkCredentials(List<Account> accounts, String login, String password) {
        int index = findAccountIndex(accounts, login);
        if (index == -1 || !isPasswordCorrect(accounts.get(index), password)) {
            return null;
        }
        return accounts.get(index);
    }
}
