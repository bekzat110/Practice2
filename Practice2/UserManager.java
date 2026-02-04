package Practice2;

import java.util.ArrayList;
import java.util.List;

public class UserManager {

    private List<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }

    public void updateUser(int index, User user) {
        users.set(index, user);
    }

    public void removeUser(User user) {
        users.remove(user);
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