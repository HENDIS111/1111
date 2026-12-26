import java.util.List;

/** Курсовая работа: расчет заработной платы сотрудников предприятия. */
public class Main {

    public static void main(String[] args) {
        List<Account> accounts = FileStorage.loadAccounts();
        List<Employee> employees = FileStorage.loadEmployees();
        Account currentAccount = authorize(accounts);
        if (currentAccount == null) {
            System.out.println(Constants.MSG_BYE);
            return;
        }
        if (currentAccount.getRole() == Constants.ROLE_ADMIN) {
            runAdminMenu(accounts, employees, currentAccount);
        } else {
            runUserMenu(employees);
        }
        System.out.println(Constants.MSG_BYE);
    }

    /** Авторизация: возвращает учетную запись или null (выход / исчерпаны попытки). */
    private static Account authorize(List<Account> accounts) {
        for (int attempt = 0; attempt < Constants.MAX_LOGIN_ATTEMPTS; attempt++) {
            String login = Input.readLine(Constants.PROMPT_LOGIN);
            if (login.isEmpty()) {
                return null;
            }
            String password = Input.readPassword(Constants.PROMPT_PASSWORD);
            Account account = Auth.checkCredentials(accounts, login, password);
            if (account != null) {
                System.out.println(Constants.MSG_LOGIN_OK + account.getLogin() + "!");
                return account;
            }
            System.out.println(Constants.MSG_LOGIN_FAIL);
        }
        System.out.println(Constants.MSG_TOO_MANY_ATTEMPTS);
        return null;
    }

    
    private static void runAdminMenu(List<Account> accounts, List<Employee> employees, Account currentAccount) {
        int choice = -1;
        while (choice != 0) {
            choice = Input.chooseMenuItem(Constants.TITLE_ADMIN, Constants.ITEMS_ADMIN);
            if (choice == 1) {
                runAccountsMenu(accounts, currentAccount);
            } else if (choice == 2) {
                runEditMenu(employees);
            } else if (choice == 3) {
                runProcessMenu(employees);
            }
        }
    }

    private static void runAccountsMenu(List<Account> accounts, Account currentAccount) {
        int choice = -1;
        while (choice != 0) {
            choice = Input.chooseMenuItem(Constants.TITLE_ACCOUNTS, Constants.ITEMS_ACCOUNTS);
            if (choice == 1) {
                AccountModule.printAccounts(accounts);
            } else if (choice == 2) {
                AccountModule.addAccount(accounts);
            } else if (choice == 3) {
                AccountModule.editAccount(accounts);
            } else if (choice == 4) {
                AccountModule.deleteAccount(accounts, currentAccount);
            }
        }
    }

    private static void runEditMenu(List<Employee> employees) {
        int choice = -1;
        while (choice != 0) {
            choice = Input.chooseMenuItem(Constants.TITLE_EDIT, Constants.ITEMS_EDIT);
            if (choice == 1) {
                DataModule.printEmployees(employees);
            } else if (choice == 2) {
                DataModule.addEmployee(employees);
            } else if (choice == 3) {
                DataModule.editEmployee(employees);
            } else if (choice == 4) {
                DataModule.deleteEmployee(employees);
            }
        }
    }

    
    private static void runUserMenu(List<Employee> employees) {
        int choice = -1;
        while (choice != 0) {
            choice = Input.chooseMenuItem(Constants.TITLE_USER, Constants.ITEMS_USER);
            if (choice == 1) {
                DataModule.printEmployees(employees);
            } else if (choice == 2) {
                runProcessMenu(employees);
            }
        }
    }

    
    private static void runProcessMenu(List<Employee> employees) {
        int choice = -1;
        while (choice != 0) {
            choice = Input.chooseMenuItem(Constants.TITLE_PROCESS, Constants.ITEMS_PROCESS);
            if (choice == 1) {
                DataModule.printSalaries(employees);
            } else if (choice == 2) {
                DataModule.printPaymentForPeriod(employees);
            } else if (choice == 3) {
                DataModule.searchEmployees(employees);
            } else if (choice == 4) {
                DataModule.sortEmployees(employees);
            }
        }
    }
}
