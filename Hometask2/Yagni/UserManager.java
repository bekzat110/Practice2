package Yagni;

import java.util.ArrayList;
import java.util.List;

public class UserManager {

    private List<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
        System.out.println("Добавлен пользователь: " + user.getName());
    }

    public void removeUser(User user) {
        users.remove(user);
        System.out.println("Удален пользователь: " + user.getName());
    }

    public void printUsers() {
        for (User user : users) {
            System.out.println(
                    user.getName() + " | " +
                            user.getEmail() + " | " +
                            user.getRole()
            );
        }
    }
}
