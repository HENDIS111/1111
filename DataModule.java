import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Работа с данными сотрудников: просмотр, редактирование, поиск, сортировка. */
public class DataModule {

    
    public static void printEmployees(List<Employee> employees) {
        if (employees.isEmpty()) {
            System.out.println(Constants.MSG_NOT_FOUND);
            return;
        }
        System.out.println(Constants.TABLE_HEADER);
        for (int i = 0; i < employees.size(); i++) {
            System.out.println(employees.get(i).toTableRow(i + 1));
        }
    }

    
    public static void addEmployee(List<Employee> employees) {
        Employee employee = readEmployee();
        if (isRecordExists(employees, employee, -1)) {
            System.out.println(Constants.MSG_RECORD_EXISTS);
            return;
        }
        employees.add(employee);
        FileStorage.saveEmployees(employees);
        System.out.println(Constants.MSG_RECORD_ADDED);
    }

    public static void editEmployee(List<Employee> employees) {
        int index = readRecordIndex(employees);
        if (index == -1) {
            return;
        }
        Employee employee = readEmployee();
        if (isRecordExists(employees, employee, index)) {
            System.out.println(Constants.MSG_RECORD_EXISTS);
            return;
        }
        employees.set(index, employee);
        FileStorage.saveEmployees(employees);
        System.out.println(Constants.MSG_RECORD_EDITED);
    }

    public static void deleteEmployee(List<Employee> employees) {
        int index = readRecordIndex(employees);
        if (index == -1) {
            return;
        }
        if (!Input.confirm(Constants.MSG_CONFIRM_DELETE)) {
            System.out.println(Constants.MSG_CANCELED);
            return;
        }
        employees.remove(index);
        FileStorage.saveEmployees(employees);
        System.out.println(Constants.MSG_RECORD_DELETED);
    }

    private static Employee readEmployee() {
        String name = Input.readText(Constants.PROMPT_FULL_NAME);
        int tab = Input.readInt(Constants.PROMPT_TAB_NUMBER, Constants.MIN_TAB_NUMBER, Constants.MAX_TAB_NUMBER);
        int year = Input.readInt(Constants.PROMPT_YEAR, Constants.MIN_YEAR, Constants.MAX_YEAR);
        int month = Input.readInt(Constants.PROMPT_MONTH, Constants.MIN_MONTH, Constants.MAX_MONTH);
        double hours = Input.readDouble(Constants.PROMPT_HOURS, 0, Constants.MAX_HOURS);
        double rate = Input.readDouble(Constants.PROMPT_RATE, 0, Double.MAX_VALUE);
        return new Employee(name, tab, year, month, hours, rate);
    }

    /** Есть ли уже запись на этого сотрудника за этот месяц (кроме записи skipIndex). */
    private static boolean isRecordExists(List<Employee> employees, Employee candidate, int skipIndex) {
        for (int i = 0; i < employees.size(); i++) {
            Employee e = employees.get(i);
            boolean same = e.getTabNumber() == candidate.getTabNumber()
                    && e.getPeriodIndex() == candidate.getPeriodIndex();
            if (i != skipIndex && same) {
                return true;
            }
        }
        return false;
    }

    /** Показывает таблицу, читает номер записи; -1, если список пуст. */
    private static int readRecordIndex(List<Employee> employees) {
        if (employees.isEmpty()) {
            System.out.println(Constants.MSG_EMPTY_LIST);
            return -1;
        }
        printEmployees(employees);
        return Input.readInt(Constants.PROMPT_RECORD_NUMBER, 1, employees.size()) - 1;
    }

    
    /** Зарплата каждого сотрудника за вычетом налога. */
    public static void printSalaries(List<Employee> employees) {
        if (employees.isEmpty()) {
            System.out.println(Constants.MSG_EMPTY_LIST);
            return;
        }
        System.out.println(Constants.SALARY_HEADER);
        for (int i = 0; i < employees.size(); i++) {
            Employee e = employees.get(i);
            System.out.println(String.format(java.util.Locale.US, "%-4d %-25s %-8d %02d.%-5d %-12.2f %-12.2f %-12.2f",
                    i + 1, e.getFullName(), e.getTabNumber(), e.getMonth(), e.getYear(),
                    Payroll.calcGrossSalary(e), Payroll.calcTax(e), Payroll.calcNetSalary(e)));
        }
    }

    /** Объем выплат сотруднику за период, вводимый с клавиатуры. */
    public static void printPaymentForPeriod(List<Employee> employees) {
        int tab = Input.readInt(Constants.PROMPT_TAB_NUMBER, Constants.MIN_TAB_NUMBER, Constants.MAX_TAB_NUMBER);
        System.out.println(Constants.MSG_FROM);
        int fromIndex = readPeriodIndex();
        System.out.println(Constants.MSG_TO);
        int toIndex = readPeriodIndex();
        if (fromIndex > toIndex) {
            System.out.println(Constants.MSG_BAD_PERIOD);
            return;
        }
        List<Employee> selected = Payroll.selectForPeriod(employees, tab, fromIndex, toIndex);
        if (selected.isEmpty()) {
            System.out.println(Constants.MSG_NOT_FOUND);
            return;
        }
        printSalaries(selected);
        System.out.printf(java.util.Locale.US, Constants.MSG_PERIOD_TOTAL, selected.size(), Payroll.sumNetSalary(selected));
    }

    private static int readPeriodIndex() {
        int year = Input.readInt(Constants.PROMPT_YEAR, Constants.MIN_YEAR, Constants.MAX_YEAR);
        int month = Input.readInt(Constants.PROMPT_MONTH, Constants.MIN_MONTH, Constants.MAX_MONTH);
        return year * Constants.MONTHS_IN_YEAR + month;
    }

    
    public static void searchEmployees(List<Employee> employees) {
        int choice = Input.chooseMenuItem(Constants.TITLE_SEARCH, Constants.ITEMS_SEARCH);
        List<Employee> found = new ArrayList<>();
        if (choice == 1) {
            found = findByName(employees, Input.readText(Constants.PROMPT_SEARCH_NAME));
        } else if (choice == 2) {
            found = findByTabNumber(employees, Input.readInt(Constants.PROMPT_TAB_NUMBER,
                    Constants.MIN_TAB_NUMBER, Constants.MAX_TAB_NUMBER));
        } else if (choice == 3) {
            found = findByYear(employees, Input.readInt(Constants.PROMPT_YEAR, Constants.MIN_YEAR, Constants.MAX_YEAR));
        } else {
            return;
        }
        printEmployees(found);
    }

    private static List<Employee> findByName(List<Employee> employees, String part) {
        List<Employee> result = new ArrayList<>();
        for (Employee e : employees) {
            if (e.getFullName().toLowerCase().contains(part.toLowerCase())) {
                result.add(e);
            }
        }
        return result;
    }

    private static List<Employee> findByTabNumber(List<Employee> employees, int tab) {
        List<Employee> result = new ArrayList<>();
        for (Employee e : employees) {
            if (e.getTabNumber() == tab) {
                result.add(e);
            }
        }
        return result;
    }

    private static List<Employee> findByYear(List<Employee> employees, int year) {
        List<Employee> result = new ArrayList<>();
        for (Employee e : employees) {
            if (e.getYear() == year) {
                result.add(e);
            }
        }
        return result;
    }

    
    public static void sortEmployees(List<Employee> employees) {
        int choice = Input.chooseMenuItem(Constants.TITLE_SORT, Constants.ITEMS_SORT);
        if (choice == 0) {
            return;
        }
        Comparator<Employee> comparator = getComparator(choice);
        if (Input.readInt(Constants.PROMPT_ORDER, 0, 1) == 0) {
            comparator = comparator.reversed();
        }
        List<Employee> sorted = new ArrayList<>(employees); 
        sorted.sort(comparator);
        printEmployees(sorted);
    }

    private static Comparator<Employee> getComparator(int choice) {
        switch (choice) {
            case 1:
                return Comparator.comparing(e -> e.getFullName().toLowerCase());
            case 2:
                return Comparator.comparingDouble(Employee::getHoursWorked);
            case 3:
                return Comparator.comparingDouble(Employee::getHourlyRate);
            default:
                return Comparator.comparingDouble(Payroll::calcNetSalary);
        }
    }
}
