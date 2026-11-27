package tatata;
import java.util.ArrayList;
import java.util.List;

public class DatabaseStorage {

    public static List<User> users = new ArrayList<>();
    public static List<TimeRecord> workDays = new ArrayList<>();

    public static void addUser(User user) {
        users.add(user);
    }

    public static void addWorkDay(TimeRecord workDay) {
        workDays.add(workDay);
    }

    public static void showAllStorageData() {

        System.out.println("=== DatabaseStorage ===");

        System.out.println("кількість користувачів: " + users.size());

        for (User user : users) {
            System.out.println(user);
        }

        System.out.println("кількість робочих записів: " + workDays.size());

        for (TimeRecord record : workDays) {
            System.out.println(record);
        }

        System.out.println("=======================");
    }
}
