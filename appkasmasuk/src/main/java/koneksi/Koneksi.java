package koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Koneksi {
    private static Connection koneksi;

    public static Connection getKoneksi() {
        // Jika koneksi belum ada, maka buat koneksi baru
        if (koneksi == null) {
            try {
                // Nama database: db_kas, user: root, password: (kosong)
                String url = "jdbc:mysql://localhost:3306/db_kas";
                String user = "root";
                String password = "";
                
                // Langsung melakukan koneksi tanpa mendaftarkan driver manual
                koneksi = DriverManager.getConnection(url, user, password);
                System.out.println("Koneksi Database Berhasil!");
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Koneksi Database Gagal: " + e.getMessage());
            }
        }
        return koneksi;
    }
}