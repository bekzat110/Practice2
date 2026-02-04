package DRY;

public class Logger {

    public void log(String level, String message) {
        System.out.println(level + ": " + message);
    }
}
