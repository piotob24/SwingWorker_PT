import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class Main extends JFrame {
    public static JLabel statusLabel;
    public static JButton startBtn;

    public Main() {
        statusLabel = new JLabel("Gotowe");
        startBtn = new JButton("Start");

        super.setTitle("Naprawione – SwingWorker");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new FlowLayout());
        this.setSize(400, 100);
        this.add(statusLabel);
        this.add(startBtn, BorderLayout.CENTER);

        startBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                new SwingWorker<Void, String>() {

                    @Override
                    protected Void doInBackground() throws Exception {
                        for (int i = 0; i < 5; i++) {
                            Thread.sleep(1000);
                            publish("Pracuję... " + (i + 1) + "s");
                        }
                        return null;
                    }

                    @Override
                    protected void process(java.util.List<String> chunks) {
                        String status = chunks.get(chunks.size() - 1);
                        statusLabel.setText(status);
                    }

                    @Override
                    protected void done() {
                        statusLabel.setText("Zakończono pomyślnie!");
                    }
                }.execute();
            }
        });

        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
}
