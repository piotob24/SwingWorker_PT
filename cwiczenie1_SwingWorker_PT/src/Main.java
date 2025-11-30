import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class Main extends JFrame {
    public static JLabel statusLabel;
    public static JButton startBtn;

    public Main() {
        statusLabel = new JLabel();
        startBtn = new JButton("Start");

        super("Zawieszenie");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new FlowLayout());
        this.setSize(400, 100);
        this.add(statusLabel);
        this.add(startBtn, BorderLayout.CENTER);

        startBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                for (int i = 0; i < 5; i++) {
                    try {
                        Thread.sleep(1000);
                        statusLabel.setText("Pracuję... " + (i + 1) + "s");
                        statusLabel.setText("Zakończono blokadę.");
                    } catch (InterruptedException ex) {
                        throw new RuntimeException(ex);
                    }
                }
            }
        });
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }}

