import java.util.List;

// Сервис: простые проверки перед обращением к DAO
public class UserService {

    private final UserDao userDao = new UserDao();

    public User create(String name, String email, int age) {
        check(name, email, age);
        return userDao.save(new User(name.trim(), email.trim().toLowerCase(), age));
    }

    public User getById(Long id) {
        return userDao.findById(id);
    }

    public List<User> getAll() {
        return userDao.findAll();
    }

    public User update(Long id, String name, String email, int age) {
        User user = userDao.findById(id);
        if (user == null) {
            throw new IllegalArgumentException("Пользователь с id=" + id + " не найден");
        }
        check(name, email, age);
        user.setName(name.trim());
        user.setEmail(email.trim().toLowerCase());
        user.setAge(age);
        return userDao.update(user);
    }

    public boolean delete(Long id) {
        return userDao.delete(id);
    }

    // Одна общая проверка для создания и обновления
    private void check(String name, String email, int age) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Некорректный email: " + email);
        }
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("Некорректный возраст: " + age);
        }
    }
}