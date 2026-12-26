import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/** Чтение и запись файлов с учетными записями и данными сотрудников. */
public class FileStorage {

    /** Загружает учетные записи; если файла нет - создает его с администратором. */
    public static List<Account> loadAccounts() {
        List<Account> accounts = new ArrayList<>();
        Path path = Paths.get(Constants.FILE_ACCOUNTS);
        if (!Files.exists(path)) {
            accounts.add(Auth.createAccount(Constants.DEFAULT_ADMIN_LOGIN,
                    Constants.DEFAULT_ADMIN_PASSWORD, Constants.ROLE_ADMIN));
            saveAccounts(accounts);
            System.out.println(Constants.MSG_ADMIN_CREATED);
            return accounts;
        }
        for (String line : readLines(path)) {
            Account account = Account.fromFileLine(line);
            if (account == null) {
                System.out.println(Constants.MSG_BAD_LINE + line);
            } else {
                accounts.add(account);
            }
        }
        return accounts;
    }

    public static void saveAccounts(List<Account> accounts) {
        List<String> lines = new ArrayList<>();
        for (Account account : accounts) {
            lines.add(account.toFileLine());
        }
        writeLines(Paths.get(Constants.FILE_ACCOUNTS), lines);
    }

    /** Загружает данные сотрудников; если файла нет - создает пустой. */
    public static List<Employee> loadEmployees() {
        List<Employee> employees = new ArrayList<>();
        Path path = Paths.get(Constants.FILE_EMPLOYEES);
        if (!Files.exists(path)) {
            writeLines(path, new ArrayList<>());
            System.out.println(Constants.MSG_EMPLOYEES_FILE_CREATED);
            return employees;
        }
        for (String line : readLines(path)) {
            Employee employee = Employee.fromFileLine(line);
            if (employee == null) {
                System.out.println(Constants.MSG_BAD_LINE + line);
            } else {
                employees.add(employee);
            }
        }
        return employees;
    }

    public static void saveEmployees(List<Employee> employees) {
        List<String> lines = new ArrayList<>();
        for (Employee employee : employees) {
            lines.add(employee.toFileLine());
        }
        writeLines(Paths.get(Constants.FILE_EMPLOYEES), lines);
    }

    private static List<String> readLines(Path path) {
        try {
            List<String> lines = new ArrayList<>();
            for (String line : Files.readAllLines(path, StandardCharsets.UTF_8)) {
                if (!line.trim().isEmpty()) {
                    lines.add(line);
                }
            }
            return lines;
        } catch (IOException e) {
            System.out.println(Constants.MSG_READ_ERROR + e.getMessage());
            return new ArrayList<>();
        }
    }

    private static void writeLines(Path path, List<String> lines) {
        try {
            Files.write(path, lines, StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.out.println(Constants.MSG_SAVE_ERROR + e.getMessage());
        }
    }
}
