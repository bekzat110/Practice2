package DRY;

public class DatabaseService {

    public void connect() {
        System.out.println("Подключение к БД: " + Config.CONNECTION_STRING);
    }
}