import java.util.Locale;

/** Запись о сотруднике за один месяц. */
public class Employee {
    private String fullName;
    private int tabNumber;
    private int year;
    private int month;
    private double hoursWorked;
    private double hourlyRate;

    public Employee(String fullName, int tabNumber, int year, int month, double hoursWorked, double hourlyRate) {
        this.fullName = fullName;
        this.tabNumber = tabNumber;
        this.year = year;
        this.month = month;
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    public String getFullName() { return fullName; }
    public int getTabNumber() { return tabNumber; }
    public int getYear() { return year; }
    public int getMonth() { return month; }
    public double getHoursWorked() { return hoursWorked; }
    public double getHourlyRate() { return hourlyRate; }

    /** Порядковый номер месяца (для сравнения периодов). */
    public int getPeriodIndex() {
        return year * Constants.MONTHS_IN_YEAR + month;
    }

    public String toFileLine() {
        String sep = Constants.SEPARATOR;
        return fullName + sep + tabNumber + sep + year + sep + month + sep + hoursWorked + sep + hourlyRate;
    }

    /** Создает запись из строки файла; null, если строка некорректна. */
    public static Employee fromFileLine(String line) {
        String[] p = line.split(Constants.SEPARATOR);
        if (p.length != 6) {
            return null;
        }
        try {
            return new Employee(p[0], Integer.parseInt(p[1].trim()), Integer.parseInt(p[2].trim()),
                    Integer.parseInt(p[3].trim()), Double.parseDouble(p[4].trim()), Double.parseDouble(p[5].trim()));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /** Строка таблицы с данными. */
    public String toTableRow(int number) {
        return String.format(Locale.US, "%-4d %-25s %-8d %-6d %-6d %-8.1f %-8.2f",
                number, fullName, tabNumber, year, month, hoursWorked, hourlyRate);
    }
}
