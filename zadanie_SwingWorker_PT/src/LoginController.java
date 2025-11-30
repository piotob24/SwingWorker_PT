import javax.swing.*;

public class LoginController {

    private LoginView view;
    private LoginModel model;

    public LoginController(LoginView view, LoginModel model) {
        this.view = view;
        this.model = model;

        view.btnLogin.addActionListener(e -> checkLogin());
    }

    private void checkLogin() {

        new SwingWorker<Boolean, Void>() {

            @Override
            protected Boolean doInBackground() {
                view.btnLogin.setEnabled(false);
                view.labelStatus.setText("Trwa weryfikacja...");

                String login = view.textUser.getText();
                String pass = String.valueOf(view.textPass.getPassword());

                return model.validateLogin(login, pass);
            }

            @Override
            protected void done() {
                try {
                    boolean ok = get();

                    if (ok) {
                        view.labelStatus.setText("Logowanie pomyślne!");
                    } else {
                        view.labelStatus.setText("Błędny login lub hasło!");
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }

                view.btnLogin.setEnabled(true);
            }
        }.execute();
    }
}
