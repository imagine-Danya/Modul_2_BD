import java.util.List;
import java.util.Scanner;

// Консоль: показывает меню и печатает результаты
public class ConsoleMenu {

    private final UserService userService = new UserService();
    private final Scanner scanner = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println();
            System.out.println("=== МЕНЮ ===");
            System.out.println("1 - создать пользователя");
            System.out.println("2 - найти по ID");
            System.out.println("3 - показать всех");
            System.out.println("4 - обновить");
            System.out.println("5 - удалить");
            System.out.println("0 - выход");
            System.out.print("Выбор: ");

            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> create();
                    case "2" -> find();
                    case "3" -> list();
                    case "4" -> update();
                    case "5" -> delete();
                    case "0" -> {
                        System.out.println("Пока!");
                        return;
                    }
                    default -> System.out.println("Неверный выбор");
                }
            } catch (Exception e) {
                // Любая ошибка не роняет программу, а печатается в консоль
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private void create() {
        System.out.print("Имя: ");
        String name = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Возраст: ");
        int age = readInt();

        System.out.println("Создан: " + userService.create(name, email, age));
    }

    private void find() {
        System.out.print("ID: ");
        long id = readLong();
        User user = userService.getById(id);
        System.out.println(user == null ? "Не найден" : user.toString());
    }

    private void list() {
        List<User> users = userService.getAll();
        if (users.isEmpty()) {
            System.out.println("Список пуст");
        } else {
            users.forEach(System.out::println);
        }
    }

    private void update() {
        System.out.print("ID: ");
        long id = readLong();
        System.out.print("Новое имя: ");
        String name = scanner.nextLine();
        System.out.print("Новый email: ");
        String email = scanner.nextLine();
        System.out.print("Новый возраст: ");
        int age = readInt();

        System.out.println("Обновлён: " + userService.update(id, name, email, age));
    }

    private void delete() {
        System.out.print("ID: ");
        long id = readLong();
        System.out.println(userService.delete(id) ? "Удалён" : "Не найден");
    }

    // Читает число, пока пользователь не введёт нормальное
    private int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Введите число: ");
            }
        }
    }

    private long readLong() {
        while (true) {
            try {
                return Long.parseLong(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Введите число (ID): ");
            }
        }
    }
}