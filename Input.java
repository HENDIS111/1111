import java.io.Console;
import java.util.Scanner;

/** Ввод данных с клавиатуры с проверкой корректности. */
public class Input {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static String readLine(String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine().trim();
    }

    /** Непустая строка без разделителя. */
    public static String readText(String prompt) {
        while (true) {
            String text = readLine(prompt);
            if (!text.isEmpty() && !text.contains(Constants.SEPARATOR)) {
                return text;
            }
            System.out.println(Constants.MSG_BAD_TEXT);
        }
    }

    public static int readInt(String prompt, int min, int max) {
        while (true) {
            try {
                int value = Integer.parseInt(readLine(prompt));
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println(Constants.MSG_OUT_OF_RANGE);
            } catch (NumberFormatException e) {
                System.out.println(Constants.MSG_BAD_NUMBER);
            }
        }
    }

    public static double readDouble(String prompt, double min, double max) {
        while (true) {
            try {
                double value = Double.parseDouble(readLine(prompt).replace(',', '.'));
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println(Constants.MSG_OUT_OF_RANGE);
            } catch (NumberFormatException e) {
                System.out.println(Constants.MSG_BAD_NUMBER);
            }
        }
    }

    /** Ввод пароля (с маскировкой, если доступна консоль). */
    public static String readPassword(String prompt) {
        Console console = System.console();
        if (console == null) {
            return readLine(prompt);
        }
        return new String(console.readPassword(prompt));
    }

    /** Запрос подтверждения: true - да. */
    public static boolean confirm(String question) {
        return readInt(question, 0, 1) == 1;
    }

    /** Показывает меню и возвращает выбранный пункт (0 - назад). */
    public static int chooseMenuItem(String title, String[] items) {
        System.out.println();
        System.out.println(title);
        for (int i = 0; i < items.length; i++) {
            System.out.println((i + 1) + " - " + items[i]);
        }
        System.out.println("0 - Назад/выход");
        return readInt(Constants.PROMPT_MENU, 0, items.length);
    }
}
