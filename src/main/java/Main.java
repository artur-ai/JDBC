import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/mydb";
        String user = "postgres";
        String password = "1234";

        try (Connection connection = DriverManager.getConnection(url, user, password)) {

            UserDao userDao = new UserDao(connection);
            userDao.createTable();


            userDao.addUser(new User("Artur", "mauboroda.arturtu@gmail.com"));
            userDao.addUser(new User("Masha", "masha@gmail.com"));
            userDao.addUser(new User("Sasha", "sasha@gmail.com"));
            userDao.addUser(new User("Bob", "bob@gmail.com"));

            userDao.deleteUsersByiD(11);
            userDao.deleteUsersByEmail("sasha@gmail.com");



            List<User> users = userDao.getAllUsers();
            for (User myUser : users) {
                System.out.println(myUser);
            }

        } catch (SQLException exception) {
            logger.log(Level.SEVERE, "Error with connection", exception);
        }
    }
}
