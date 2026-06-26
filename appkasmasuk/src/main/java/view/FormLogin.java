package view;

import java.awt.*;
import javax.swing.*;

public class FormLogin extends JFrame {
    
    private JTextField txtUsername;
    private JPasswordField txtPassword;

    public FormLogin() {
        setTitle("Login - Buku Kas Masuk");
        setSize(700, 400); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
        setLayout(new BorderLayout());

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {}

        // Panel Utama dibagi menjadi dua: Kiri (Info) dan Kanan (Form Login)
        JPanel panelMain = new JPanel(new GridLayout(1, 2));

        // --- BAGIAN KIRI (Penjelasan Aplikasi) ---
        JPanel panelKiri = new JPanel(new GridBagLayout());
        panelKiri.setBackground(new Color(41, 128, 185)); // Biru Elegan
        
        String teksInfo = "<html><div style='text-align: center; color: white;'>"
                        + "<h1 style='font-size: 26px; margin-bottom: 5px;'>Buku Kas Masuk</h1>"
                        + "<p style='font-size: 13px; margin-bottom: 25px;'>Sistem Manajemen Keuangan<br>Pribadi & Bisnis</p>"
                        + "<p style='font-size: 11px; text-align: left;'>"
                        + "&#10004; Catat Kas Masuk & Keluar secara efisien<br><br>"
                        + "&#10004; Pantau saldo akhir secara real-time<br><br>"
                        + "&#10004; Data aman tersimpan di Database MySQL"
                        + "</p></div></html>";
                        
        JLabel lblInfo = new JLabel(teksInfo);
        panelKiri.add(lblInfo);

        // --- BAGIAN KANAN (Form Login) ---
        JPanel panelKanan = new JPanel(new GridBagLayout());
        panelKanan.setBackground(Color.WHITE);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 20, 10, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        
        JLabel lblJudul = new JLabel("Silakan Login", SwingConstants.CENTER);
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblJudul.setForeground(new Color(41, 128, 185));
        gbc.gridy = 0;
        panelKanan.add(lblJudul, gbc);

        JLabel lblUser = new JLabel("Username:");
        gbc.gridy = 1;
        gbc.insets = new Insets(20, 20, 0, 20); 
        panelKanan.add(lblUser, gbc);
        
        txtUsername = new JTextField(15);
        gbc.gridy = 2;
        gbc.insets = new Insets(5, 20, 10, 20);
        panelKanan.add(txtUsername, gbc);

        JLabel lblPass = new JLabel("Password:");
        gbc.gridy = 3;
        gbc.insets = new Insets(5, 20, 0, 20);
        panelKanan.add(lblPass, gbc);
        
        txtPassword = new JPasswordField(15);
        gbc.gridy = 4;
        gbc.insets = new Insets(5, 20, 20, 20);
        panelKanan.add(txtPassword, gbc);

        // --- Tombol Login dengan perbaikan warna ---
        JButton btnLogin = new JButton("Masuk Aplikasi");
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLogin.setBackground(new Color(39, 174, 96)); // Hijau
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Perintah khusus agar warna tombol muncul
        btnLogin.setOpaque(true);
        btnLogin.setBorderPainted(false);
        btnLogin.setFocusPainted(false);
        
        btnLogin.addActionListener(e -> prosesLogin());

        gbc.gridy = 5;
        gbc.insets = new Insets(10, 20, 10, 20);
        panelKanan.add(btnLogin, gbc);

        panelMain.add(panelKiri);
        panelMain.add(panelKanan);
        add(panelMain, BorderLayout.CENTER);
    }

    private void prosesLogin() {
        if (txtUsername.getText().equals("admin") && new String(txtPassword.getPassword()).equals("admin")) {
            new FormKasMasuk().setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Username atau Password Salah!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormLogin().setVisible(true));
    }
}