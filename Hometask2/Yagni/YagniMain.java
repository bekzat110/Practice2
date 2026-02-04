package Yagni;

public class YagniMain {

    public static void main(String[] args) {

        UserManager manager = new UserManager();

        User user1 = new User("Alex", "alex@mail.com", "Admin");
        User user2 = new User("Bob", "bob@mail.com", "User");

        manager.addUser(user1);
        manager.addUser(user2);

        System.out.println("\nСписок пользователей:");
        manager.printUsers();

        FileReader reader = new FileReader();
        System.out.println("\nЧтение файла:");
        System.out.println(reader.readFile("test.txt"));

        ReportGenerator report = new ReportGenerator();
        report.generateReport();
    }
}