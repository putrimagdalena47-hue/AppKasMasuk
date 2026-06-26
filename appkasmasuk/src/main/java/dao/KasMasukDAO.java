package dao;

import model.KasMasuk;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import koneksi.Koneksi; // Memanggil class Koneksi milikmu

public class KasMasukDAO {
    private Connection conn;

    public KasMasukDAO() {
        conn = Koneksi.getKoneksi();
    }

    public boolean insert(KasMasuk k) {
        String sql = "INSERT INTO tb_transaksi (tanggal, keterangan, tipe, nominal) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, k.getTanggal());
            ps.setString(2, k.getKeterangan());
            ps.setString(3, k.getTipe());
            ps.setDouble(4, k.getNominal());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(KasMasuk k) {
        // Tanggal diikutkan dalam update agar data tanggal lama tersimpan
        String sql = "UPDATE tb_transaksi SET tanggal=?, keterangan=?, tipe=?, nominal=? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, k.getTanggal());
            ps.setString(2, k.getKeterangan());
            ps.setString(3, k.getTipe());
            ps.setDouble(4, k.getNominal());
            ps.setInt(5, k.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM tb_transaksi WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<KasMasuk> getAll() {
        List<KasMasuk> list = new ArrayList<>();
        String sql = "SELECT * FROM tb_transaksi ORDER BY id DESC";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new KasMasuk(
                        rs.getInt("id"),
                        rs.getString("tanggal"),
                        rs.getString("keterangan"),
                        rs.getString("tipe"),
                        rs.getDouble("nominal")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public double getTotal(String tipe) {
        double total = 0;
        String sql = "SELECT SUM(nominal) AS total FROM tb_transaksi WHERE tipe=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tipe);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                total = rs.getDouble("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return total;
    }
}