import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LogFilter filter = new SevereLogFilter();

        System.out.print("Введіть шлях до вхідного файлу: ");
        String source = sc.nextLine();

        System.out.print("Введіть шлях до вихідного файлу: ");
        String target = sc.nextLine();

        System.out.println("Оберіть рівень логування:");
        System.out.println("1 - CRITICAL");
        System.out.println("2 - ERROR");
        System.out.println("3 - WARNING");
        System.out.println("4 - INFO");
        System.out.println("5 - DEBUG");

        int choice = sc.nextInt();

        LogLevel level = null;

        switch (choice) {
            case 1: level = LogLevel.CRITICAL; break;
            case 2: level = LogLevel.ERROR; break;
            case 3: level = LogLevel.WARNING; break;
            case 4: level = LogLevel.INFO; break;
            case 5: level = LogLevel.DEBUG; break;
            default:
                System.out.println("Невірний вибір");
                return;
        }

        filter.filter(source, target, level);
    }
}