import java.util.ArrayList;
import java.util.List;

/** Расчет заработной платы. */
public class Payroll {

    /** Начислено: часы сверх нормы оплачиваются в двойном размере. */
    public static double calcGrossSalary(Employee employee) {
        double hours = employee.getHoursWorked();
        double normalHours = Math.min(hours, Constants.NORMAL_HOURS);
        double overtimeHours = Math.max(0, hours - Constants.NORMAL_HOURS);
        return (normalHours + overtimeHours * Constants.OVERTIME_COEF) * employee.getHourlyRate();
    }

    public static double calcTax(Employee employee) {
        return calcGrossSalary(employee) * Constants.TAX_RATE;
    }

    /** Зарплата за вычетом подоходного налога. */
    public static double calcNetSalary(Employee employee) {
        return calcGrossSalary(employee) - calcTax(employee);
    }

    /** Записи сотрудника за период (границы - порядковые номера месяцев). */
    public static List<Employee> selectForPeriod(List<Employee> employees, int tabNumber, int fromIndex, int toIndex) {
        List<Employee> result = new ArrayList<>();
        for (Employee employee : employees) {
            int period = employee.getPeriodIndex();
            if (employee.getTabNumber() == tabNumber && period >= fromIndex && period <= toIndex) {
                result.add(employee);
            }
        }
        return result;
    }

    public static double sumNetSalary(List<Employee> employees) {
        double total = 0;
        for (Employee employee : employees) {
            total += calcNetSalary(employee);
        }
        return total;
    }
}
