import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {

    JTextField textUser;
    JPasswordField textPass;
    JButton btnLogin;
    JLabel labelStatus;

    public LoginView() {

        setTitle("Logowanie z bazą danych");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 5, 5, 5);
        c.fill = GridBagConstraints.HORIZONTAL;

        c.gridx = 0; c.gridy = 0;
        add(new JLabel("Użytkownik:"), c);

        c.gridx = 1;
        textUser = new JTextField(15);
        add(textUser, c);


        c.gridx = 0; c.gridy = 1;
        add(new JLabel("Hasło:"), c);

        c.gridx = 1;
        textPass = new JPasswordField(15);
        add(textPass, c);


        c.gridx = 0; c.gridy = 2;
        c.gridwidth = 2;
        c.anchor = GridBagConstraints.CENTER;
        btnLogin = new JButton("Zaloguj");
        add(btnLogin, c);


        c.gridy = 3;
        labelStatus = new JLabel(" ");
        labelStatus.setHorizontalAlignment(SwingConstants.CENTER);
        labelStatus.setForeground(Color.RED);
        add(labelStatus, c);

        setVisible(true);
    }
}
