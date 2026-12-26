/** Учетная запись пользователя системы. */
public class Account {
    private String login;
    private String saltedHashPassword; 
    private String salt;               
    private int role;                  

    public Account(String login, String saltedHashPassword, String salt, int role) {
        this.login = login;
        this.saltedHashPassword = saltedHashPassword;
        this.salt = salt;
        this.role = role;
    }

    public String getLogin() { return login; }
    public String getSaltedHashPassword() { return saltedHashPassword; }
    public String getSalt() { return salt; }
    public int getRole() { return role; }
    public void setRole(int role) { this.role = role; }

    public void setPassword(String saltedHashPassword, String salt) {
        this.saltedHashPassword = saltedHashPassword;
        this.salt = salt;
    }

    /** Строка для записи в файл. */
    public String toFileLine() {
        String sep = Constants.SEPARATOR;
        return login + sep + saltedHashPassword + sep + salt + sep + role;
    }

    /** Создает учетную запись из строки файла; null, если строка некорректна. */
    public static Account fromFileLine(String line) {
        String[] parts = line.split(Constants.SEPARATOR);
        if (parts.length != 4) {
            return null;
        }
        try {
            return new Account(parts[0], parts[1], parts[2], Integer.parseInt(parts[3].trim()));
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
