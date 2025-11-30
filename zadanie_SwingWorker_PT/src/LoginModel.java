import java.sql.*;

public class LoginModel {

    private final String url = "jdbc:mysql://localhost:3306/login_app";
    private final String user = "root";
    private final String password = "";

    public boolean validateLogin(String login, String pass) {

        String sql = "SELECT * FROM users WHERE login = ? AND pass = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, login);
            stmt.setString(2, pass);

            ResultSet rs = stmt.executeQuery();
            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
