import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

public class Launcher extends JFrame {

    private JTextField usernameField;
    private JTextField serverField;

    public Launcher() {
        setTitle("Gemini Client Launcher");
        setSize(400, 450); // Еще немного увеличили высоту для подсказок
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Темная тема
        getContentPane().setBackground(new Color(30, 30, 30));
        setLayout(null);

        // Заголовок
        JLabel titleLabel = new JLabel("Gemini Client", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBounds(0, 20, 400, 50);
        add(titleLabel);

        // Выбор версии
        JLabel versionLabel = new JLabel("Версия:");
        versionLabel.setForeground(Color.LIGHT_GRAY);
        versionLabel.setBounds(50, 90, 100, 30);
        add(versionLabel);

        String[] versions = {"1.16.5 (Fabric)", "1.17.1 (Coming Soon)"};
        JComboBox<String> versionBox = new JComboBox<>(versions);
        versionBox.setBounds(120, 90, 200, 30);
        add(versionBox);

        // Ввод НИКА
        JLabel nameLabel = new JLabel("Никнейм:");
        nameLabel.setForeground(Color.LIGHT_GRAY);
        nameLabel.setBounds(50, 140, 100, 30);
        add(nameLabel);

        usernameField = new JTextField("Player");
        usernameField.setBounds(120, 140, 200, 30);
        usernameField.setBackground(new Color(50, 50, 50));
        usernameField.setForeground(Color.WHITE);
        usernameField.setCaretColor(Color.WHITE);
        usernameField.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        add(usernameField);

        // Ввод IP СЕРВЕРА
        JLabel ipLabel = new JLabel("IP Сервера:");
        ipLabel.setForeground(Color.LIGHT_GRAY);
        ipLabel.setBounds(50, 190, 100, 30);
        add(ipLabel);

        serverField = new JTextField("");
        serverField.setBounds(120, 190, 200, 30);
        serverField.setBackground(new Color(50, 50, 50));
        serverField.setForeground(Color.WHITE);
        serverField.setCaretColor(Color.WHITE);
        serverField.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        add(serverField);

        // Подсказка
        JLabel hintLabel = new JLabel("(Оставьте пустым, чтобы открыть Меню)", SwingConstants.CENTER);
        hintLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        hintLabel.setForeground(Color.GRAY);
        hintLabel.setBounds(0, 230, 400, 20);
        add(hintLabel);

        // Кнопка ИГРАТЬ
        JButton playButton = new JButton("ИГРАТЬ");
        playButton.setBounds(100, 270, 200, 50);
        playButton.setBackground(new Color(0, 153, 76));
        playButton.setForeground(Color.WHITE);
        playButton.setFont(new Font("Segoe UI", Font.BOLD, 18));
        playButton.setFocusPainted(false);
        playButton.setBorderPainted(false);
        
        playButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                launchGame();
            }
        });
        add(playButton);

        // Статус
        JLabel statusLabel = new JLabel("Готов к запуску", SwingConstants.CENTER);
        statusLabel.setForeground(Color.GRAY);
        statusLabel.setBounds(0, 360, 400, 20);
        add(statusLabel);
    }

    private void launchGame() {
        try {
            String username = usernameField.getText().trim();
            if (username.isEmpty()) username = "Player";

            String serverIp = serverField.getText().trim();
            if (serverIp.isEmpty()) serverIp = "NONE";

            // Передаем никнейм и IP в run.bat
            ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "run.bat", username, serverIp);
            pb.directory(new File("."));
            pb.start();
            
            System.exit(0); 
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Ошибка запуска: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            new Launcher().setVisible(true);
        });
    }
}
