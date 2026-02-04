package Practice2;

public class PracticeMain {

    public static void main(String[] args) {

        UserManager manager = new UserManager();

        User user1 = new User("Batyr", "batyr@gmail.com", "Admin");
        User user2 = new User("Arman", "arman@gmail.com", "User");

        manager.addUser(user1);
        manager.addUser(user2);

        System.out.println("Пользователи:");
        manager.printUsers();

        User updatedUser = new User("Dauren", "dauren@mail.com", "Admin");
        manager.updateUser(1, updatedUser);

        System.out.println("\nПосле обновления:");
        manager.printUsers();

        manager.removeUser(user1);

        System.out.println("\nПосле удаления:");
        manager.printUsers();
    }
}