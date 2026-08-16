import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {

    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        log.info("Приложение user-service запущено");
        new ConsoleMenu().start();   // Console -> Service -> DAO -> PostgreSQL
        log.info("Приложение завершено");
    }
}