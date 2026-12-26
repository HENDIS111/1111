/** Все константы программы: имена файлов, параметры расчета, тексты сообщений. */
public final class Constants {
    private Constants() { }

    
    public static final String FILE_ACCOUNTS = "accounts.txt";
    public static final String FILE_EMPLOYEES = "employees.txt";
    public static final String SEPARATOR = ";";
    public static final String HASH_ALGORITHM = "SHA-256";
    public static final int SALT_BYTES = 8;

    
    public static final String DEFAULT_ADMIN_LOGIN = "admin";
    public static final String DEFAULT_ADMIN_PASSWORD = "admin";
    public static final int ROLE_USER = 0;
    public static final int ROLE_ADMIN = 1;
    public static final int MAX_LOGIN_ATTEMPTS = 3;

    
    public static final double NORMAL_HOURS = 144;      
    public static final double OVERTIME_COEF = 2.0;     
    public static final double TAX_RATE = 0.12;         

    
    public static final int MIN_YEAR = 1990;
    public static final int MAX_YEAR = 2100;
    public static final int MIN_MONTH = 1;
    public static final int MAX_MONTH = 12;
    public static final int MONTHS_IN_YEAR = 12;
    public static final double MAX_HOURS = 744;         
    public static final int MIN_TAB_NUMBER = 1;
    public static final int MAX_TAB_NUMBER = 999999;

    
    public static final String MSG_BYE = "Работа программы завершена.";
    public static final String MSG_BAD_NUMBER = "Ошибка: введите число.";
    public static final String MSG_OUT_OF_RANGE = "Ошибка: значение вне допустимого диапазона.";
    public static final String MSG_BAD_TEXT = "Ошибка: строка пустая или содержит символ ';'.";
    public static final String MSG_BAD_YES_NO = "Ошибка: введите 1 (да) или 0 (нет).";
    public static final String MSG_NOT_FOUND = "Ничего не найдено.";
    public static final String MSG_EMPTY_LIST = "Список пуст.";
    public static final String MSG_BAD_NUMBER_OF_RECORD = "Ошибка: записи с таким номером нет.";
    public static final String MSG_CONFIRM_DELETE = "Вы действительно хотите удалить запись? (1 - да, 0 - нет): ";
    public static final String MSG_CANCELED = "Действие отменено.";
    public static final String MSG_SAVE_ERROR = "Ошибка записи в файл: ";
    public static final String MSG_READ_ERROR = "Ошибка чтения файла: ";
    public static final String MSG_BAD_LINE = "Пропущена некорректная строка файла: ";

    
    public static final String MSG_ADMIN_CREATED = "Файл учетных записей не найден. Создан администратор admin / admin.";
    public static final String MSG_EMPLOYEES_FILE_CREATED = "Файл с данными не найден. Создан пустой файл.";
    public static final String PROMPT_LOGIN = "Логин (пустая строка - выход): ";
    public static final String PROMPT_PASSWORD = "Пароль: ";
    public static final String MSG_LOGIN_OK = "Вход выполнен. Добро пожаловать, ";
    public static final String MSG_LOGIN_FAIL = "Неверный логин или пароль.";
    public static final String MSG_TOO_MANY_ATTEMPTS = "Превышено число попыток входа.";

    
    public static final String TITLE_ADMIN = "=== МЕНЮ АДМИНИСТРАТОРА ===";
    public static final String[] ITEMS_ADMIN = {"Управление учетными записями", "Работа с данными (редактирование)", "Обработка данных"};
    public static final String TITLE_USER = "=== МЕНЮ ПОЛЬЗОВАТЕЛЯ ===";
    public static final String[] ITEMS_USER = {"Просмотр всех данных", "Обработка данных"};
    public static final String TITLE_ACCOUNTS = "=== УЧЕТНЫЕ ЗАПИСИ ===";
    public static final String[] ITEMS_ACCOUNTS = {"Просмотр", "Добавить", "Редактировать", "Удалить"};
    public static final String TITLE_EDIT = "=== РЕДАКТИРОВАНИЕ ДАННЫХ ===";
    public static final String[] ITEMS_EDIT = {"Просмотр всех данных", "Добавить запись", "Редактировать запись", "Удалить запись"};
    public static final String TITLE_PROCESS = "=== ОБРАБОТКА ДАННЫХ ===";
    public static final String[] ITEMS_PROCESS = {"Зарплата всех сотрудников (после налога)", "Выплаты сотруднику за период", "Поиск", "Сортировка"};
    public static final String TITLE_SEARCH = "=== ПОИСК ===";
    public static final String[] ITEMS_SEARCH = {"По Ф.И.О.", "По табельному номеру", "По году"};
    public static final String TITLE_SORT = "=== СОРТИРОВКА ===";
    public static final String[] ITEMS_SORT = {"По Ф.И.О.", "По отработанным часам", "По почасовому тарифу", "По зарплате (после налога)"};
    public static final String PROMPT_MENU = "Ваш выбор (0 - назад/выход): ";

    
    public static final String PROMPT_NEW_LOGIN = "Новый логин: ";
    public static final String PROMPT_NEW_PASSWORD = "Пароль: ";
    public static final String PROMPT_NEW_PASSWORD_KEEP = "Новый пароль (Enter - оставить прежний): ";
    public static final String PROMPT_ROLE = "Роль (1 - администратор, 0 - пользователь): ";
    public static final String MSG_LOGIN_EXISTS = "Ошибка: такой логин уже существует.";
    public static final String MSG_ACCOUNT_ADDED = "Учетная запись добавлена.";
    public static final String MSG_ACCOUNT_EDITED = "Учетная запись изменена.";
    public static final String MSG_ACCOUNT_DELETED = "Учетная запись удалена.";
    public static final String MSG_CANT_DELETE_SELF = "Ошибка: нельзя удалить собственную учетную запись.";
    public static final String PROMPT_ACCOUNT_NUMBER = "Номер учетной записи: ";

    
    public static final String PROMPT_RECORD_NUMBER = "Номер записи: ";
    public static final String PROMPT_FULL_NAME = "Ф.И.О.: ";
    public static final String PROMPT_TAB_NUMBER = "Табельный номер: ";
    public static final String PROMPT_YEAR = "Год: ";
    public static final String PROMPT_MONTH = "Месяц (1-12): ";
    public static final String PROMPT_HOURS = "Отработано часов за месяц: ";
    public static final String PROMPT_RATE = "Почасовой тариф: ";
    public static final String PROMPT_SEARCH_NAME = "Введите часть Ф.И.О.: ";
    public static final String PROMPT_ORDER = "Порядок (1 - по возрастанию, 0 - по убыванию): ";
    public static final String MSG_RECORD_ADDED = "Запись добавлена.";
    public static final String MSG_RECORD_EDITED = "Запись изменена.";
    public static final String MSG_RECORD_DELETED = "Запись удалена.";
    public static final String MSG_RECORD_EXISTS = "Ошибка: запись на этого сотрудника за этот месяц уже есть.";

    
    public static final String MSG_FROM = "--- Начало периода ---";
    public static final String MSG_TO = "--- Конец периода ---";
    public static final String MSG_BAD_PERIOD = "Ошибка: начало периода позже конца.";
    public static final String MSG_PERIOD_TOTAL = "Записей за период: %d. Итого выплачено (после налога): %.2f%n";

    
    public static final String TABLE_HEADER = String.format("%-4s %-25s %-8s %-6s %-6s %-8s %-8s",
            "№", "Ф.И.О.", "Таб.№", "Год", "Месяц", "Часы", "Тариф");
    public static final String SALARY_HEADER = String.format("%-4s %-25s %-8s %-8s %-12s %-12s %-12s",
            "№", "Ф.И.О.", "Таб.№", "Период", "Начислено", "Налог 12%", "На руки");
}
