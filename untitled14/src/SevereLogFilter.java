import java.io.*;
import java.util.Scanner;

public class SevereLogFilter implements LogFilter {

    @Override
    public void filter(String sourceFile, String targetFile, LogLevel level) {

        try (
                FileReader fr = new FileReader(sourceFile);
                BufferedReader br = new BufferedReader(fr);
                Scanner scanner = new Scanner(br);

                FileWriter fw = new FileWriter(targetFile);
                BufferedWriter bw = new BufferedWriter(fw);
                PrintWriter writer = new PrintWriter(bw)
        ) {

            while (scanner.hasNextLine()) {

                String line = scanner.nextLine();

                if (matchesLevel(line, level)) {
                    writer.println(line);
                }
            }

            System.out.println("Фільтрація завершена");

        } catch (IOException e) {
            System.out.println("Помилка роботи з файлом: " + e.getMessage());
        }
    }

    private boolean matchesLevel(String line, LogLevel level) {

        switch (level) {

            case CRITICAL:
                return line.contains("[CRITICAL]");

            case ERROR:
                return line.contains("[ERROR]");

            case WARNING:
                return line.contains("[WARNING]");

            case INFO:
                return line.contains("[INFO]");

            case DEBUG:
                return line.contains("[DEBUG]");

            default:
                return false;
        }
    }
}