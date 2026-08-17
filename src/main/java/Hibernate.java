import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Hibernate {

    private static SessionFactory sessionFactory;

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                sessionFactory = new Configuration().configure().buildSessionFactory();
            } catch (Exception e) {
                System.err.println("НЕ УДАЛОСЬ ПОДКЛЮЧИТЬСЯ К PostgreSQL");
                System.err.println("Настоящая причина: " + rootMessage(e));
                System.err.println("Проверьте по шагам:");
                System.err.println("1) Служба PostgreSQL запущена (Win+R -> services.msc -> postgresql -> Запустить);");
                System.err.println("2) В hibernate.cfg.xml вписан ВАШ пароль от пользователя postgres;");
                System.err.println("3) Создана база данных user_service.");
                throw new IllegalStateException("Ошибка подключения к PostgreSQL", e);
            }
        }
        return sessionFactory;
    }

    private static String rootMessage(Throwable t) {
        Throwable root = t;
        while (root.getCause() != null) {
            root = root.getCause();
        }
        return root.getMessage();
    }
}