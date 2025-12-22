import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

public class Launcher extends JFrame {

    public Launcher() {
        setTitle("Gemini Client Launcher");
        setSize(400, 300);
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
        titleLabel.setBounds(0, 30, 400, 50);
        add(titleLabel);

        // Выбор версии (пока декоративный, так как у нас настроена 1.16.5)
        JLabel versionLabel = new JLabel("Версия:");
        versionLabel.setForeground(Color.LIGHT_GRAY);
        versionLabel.setBounds(50, 100, 100, 30);
        add(versionLabel);

        String[] versions = {"1.16.5 (Fabric)", "1.17.1 (Coming Soon)"};
        JComboBox<String> versionBox = new JComboBox<>(versions);
        versionBox.setBounds(120, 100, 200, 30);
        add(versionBox);

        // Кнопка ИГРАТЬ
        JButton playButton = new JButton("ИГРАТЬ");
        playButton.setBounds(100, 180, 200, 50);
        playButton.setBackground(new Color(0, 153, 76)); // Зеленый цвет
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
        statusLabel.setBounds(0, 240, 400, 20);
        add(statusLabel);
    }

    private void launchGame() {
        try {
            // Запускаем run.bat
            ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "run.bat");
            pb.directory(new File("."));
            pb.start();
            
            // Закрываем лаунчер после запуска (или можно оставить)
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
