import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;


public class UserDao {

    private static final Logger log = LoggerFactory.getLogger(UserDao.class);
    private final SessionFactory factory = Hibernate.getSessionFactory();
    public User save(User user) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            session.persist(user);
            tx.commit();
            log.info("Создан пользователь id={}", user.getId());
            return user;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            log.error("Ошибка сохранения", e);
            throw new RuntimeException("Не удалось сохранить: " + e.getMessage(), e);
        }
    }

    public User findById(Long id) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            User user = session.find(User.class, id);
            tx.commit();
            return user;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            log.error("Ошибка поиска", e);
            throw new RuntimeException("Не удалось найти: " + e.getMessage(), e);
        }
    }

    public List<User> findAll() {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            List<User> users = session.createQuery("FROM User ORDER BY id", User.class)
                    .getResultList();
            tx.commit();
            return users;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            log.error("Ошибка получения списка", e);
            throw new RuntimeException("Не удалось получить список: " + e.getMessage(), e);
        }
    }

    public User update(User user) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            session.merge(user);
            tx.commit();
            log.info("Обновлён пользователь id={}", user.getId());
            return user;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            log.error("Ошибка обновления", e);
            throw new RuntimeException("Не удалось обновить: " + e.getMessage(), e);
        }
    }

    public boolean delete(Long id) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            User user = session.find(User.class, id);
            if (user == null) {
                tx.commit();
                return false;
            }
            session.remove(user);
            tx.commit();
            log.info("Удалён пользователь id={}", id);
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            log.error("Ошибка удаления", e);
            throw new RuntimeException("Не удалось удалить: " + e.getMessage(), e);
        }
    }
}