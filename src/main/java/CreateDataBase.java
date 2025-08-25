import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CreateDataBase {
    private static final Logger logger = Logger.getLogger(CreateDataBase.class.getName());
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/postgres";
        String user = "anastasiia";
        String password = "1234";

        try (Connection connection = DriverManager.getConnection(url, user, password);
             Statement statement = connection.createStatement()) {

            String sql = "CREATE DATABASE mydb";
            statement.executeUpdate(sql);
            System.out.println("Data base created successfully!");

        } catch (SQLException exception) {
            logger.log(Level.SEVERE, "Error with connection to Postgres", exception);
        }
    }
}
