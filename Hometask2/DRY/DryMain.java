package DRY;

public class DryMain {

    public static void main(String[] args) {

        Logger logger = new Logger();
        logger.log("INFO", "DRY пример запущен");

        DatabaseService databaseService = new DatabaseService();
        databaseService.connect();

        LoggingService loggingService = new LoggingService();
        loggingService.log("Соединение успешно");
    }
}