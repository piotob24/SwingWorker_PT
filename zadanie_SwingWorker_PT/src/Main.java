import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            LoginView view = new LoginView();
            LoginModel model = new LoginModel();
            LoginController controller = new LoginController(view, model);
        });
    }
}
