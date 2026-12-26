import java.util.List;

/** Управление учетными записями (модуль администратора). */
public class AccountModule {

    public static void printAccounts(List<Account> accounts) {
        if (accounts.isEmpty()) {
            System.out.println(Constants.MSG_EMPTY_LIST);
            return;
        }
        for (int i = 0; i < accounts.size(); i++) {
            Account account = accounts.get(i);
            String roleName = account.getRole() == Constants.ROLE_ADMIN ? "admin" : "user";
            System.out.println((i + 1) + ". " + account.getLogin() + " (" + roleName + ")");
        }
    }

    public static void addAccount(List<Account> accounts) {
        String login = Input.readText(Constants.PROMPT_NEW_LOGIN);
        if (!Auth.isLoginUnique(accounts, login)) {
            System.out.println(Constants.MSG_LOGIN_EXISTS);
            return;
        }
        String password = Input.readText(Constants.PROMPT_NEW_PASSWORD);
        int role = Input.readInt(Constants.PROMPT_ROLE, Constants.ROLE_USER, Constants.ROLE_ADMIN);
        accounts.add(Auth.createAccount(login, password, role));
        FileStorage.saveAccounts(accounts);
        System.out.println(Constants.MSG_ACCOUNT_ADDED);
    }

    public static void editAccount(List<Account> accounts) {
        printAccounts(accounts);
        int index = readAccountIndex(accounts);
        if (index == -1) {
            return;
        }
        Account account = accounts.get(index);
        String password = Input.readLine(Constants.PROMPT_NEW_PASSWORD_KEEP);
        if (!password.isEmpty()) {
            String salt = Auth.generateSalt();
            account.setPassword(Auth.hashPassword(password, salt), salt);
        }
        account.setRole(Input.readInt(Constants.PROMPT_ROLE, Constants.ROLE_USER, Constants.ROLE_ADMIN));
        FileStorage.saveAccounts(accounts);
        System.out.println(Constants.MSG_ACCOUNT_EDITED);
    }

    public static void deleteAccount(List<Account> accounts, Account currentAccount) {
        printAccounts(accounts);
        int index = readAccountIndex(accounts);
        if (index == -1) {
            return;
        }
        if (accounts.get(index).getLogin().equals(currentAccount.getLogin())) {
            System.out.println(Constants.MSG_CANT_DELETE_SELF);
            return;
        }
        if (!Input.confirm(Constants.MSG_CONFIRM_DELETE)) {
            System.out.println(Constants.MSG_CANCELED);
            return;
        }
        accounts.remove(index);
        FileStorage.saveAccounts(accounts);
        System.out.println(Constants.MSG_ACCOUNT_DELETED);
    }

    /** Читает номер записи и возвращает индекс или -1, если список пуст. */
    private static int readAccountIndex(List<Account> accounts) {
        if (accounts.isEmpty()) {
            return -1;
        }
        return Input.readInt(Constants.PROMPT_ACCOUNT_NUMBER, 1, accounts.size()) - 1;
    }
}
