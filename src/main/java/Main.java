import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {

    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        log.info("Приложение user-service запущено");
        try {
            new ConsoleMenu().start();
            log.info("Приложение завершено");
        } catch (Exception e) {
            System.err.println("Работа остановлена: " + e.getMessage());
        }
    }
}