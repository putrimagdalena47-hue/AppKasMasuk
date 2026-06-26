package view;

import dao.KasMasukDAO;
import model.KasMasuk;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class FormKasMasuk extends JFrame {
    private JTextField txtKeterangan, txtNominal;
    private JComboBox<String> cbTipe;
    private JTable tabelTransaksi;
    private DefaultTableModel tableModel;
    private JLabel lblTotalMasuk, lblTotalKeluar, lblSaldo;
    private JButton btnSimpan; 
    
    private int idTerpilih = 0;
    private String tanggalAsli = ""; // Variabel untuk menyimpan tanggal saat diedit
    private KasMasukDAO dao;

    public FormKasMasuk() {
        dao = new KasMasukDAO();
        setTitle("BukuKas Pro - Manajemen Keuangan");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        initUI();
        refreshData(); 
    }

    private void initUI() {
        // --- Header ---
        JPanel panelHeader = new JPanel();
        panelHeader.setBackground(new Color(41, 128, 185));
        panelHeader.setBorder(new EmptyBorder(15, 20, 15, 20));
        JLabel lblJudul = new JLabel("Buku Kas");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblJudul.setForeground(Color.WHITE);
        panelHeader.add(lblJudul);
        add(panelHeader, BorderLayout.NORTH);

        // --- Panel Utama ---
        JPanel panelUtama = new JPanel(new BorderLayout(15, 15));
        panelUtama.setBorder(new EmptyBorder(10, 15, 10, 15));

        // Form (Kiri)
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY), 
                "Tambah/Edit Transaksi", TitledBorder.LEFT, TitledBorder.TOP, 
                new Font("Segoe UI", Font.BOLD, 14), Color.DARK_GRAY));
        panelForm.setPreferredSize(new Dimension(300, 0));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;

        cbTipe = new JComboBox<>(new String[]{"Kas Masuk", "Kas Keluar"});
        txtKeterangan = new JTextField();
        txtNominal = new JTextField();
        btnSimpan = new JButton("Simpan Transaksi");
        btnSimpan.setBackground(new Color(39, 174, 96));
        btnSimpan.setForeground(Color.WHITE);
        btnSimpan.setOpaque(true);
        btnSimpan.setContentAreaFilled(true);
        btnSimpan.setBorderPainted(false);

        gbc.gridx = 0; gbc.gridy = 0; panelForm.add(new JLabel("Tipe Transaksi:"), gbc);
        gbc.gridy = 1; panelForm.add(cbTipe, gbc);
        gbc.gridy = 2; panelForm.add(new JLabel("Keterangan:"), gbc);
        gbc.gridy = 3; panelForm.add(txtKeterangan, gbc);
        gbc.gridy = 4; panelForm.add(new JLabel("Nominal (Rp):"), gbc);
        gbc.gridy = 5; panelForm.add(txtNominal, gbc);
        gbc.gridy = 6; gbc.insets = new Insets(20, 10, 10, 10); panelForm.add(btnSimpan, gbc);
        panelUtama.add(panelForm, BorderLayout.WEST);

        // Tabel (Kanan)
        String[] kolom = {"ID", "Tanggal", "Keterangan", "Tipe", "Nominal"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabelTransaksi = new JTable(tableModel);
        tabelTransaksi.getColumnModel().getColumn(0).setMinWidth(0);
        tabelTransaksi.getColumnModel().getColumn(0).setMaxWidth(0);
        tabelTransaksi.getColumnModel().getColumn(0).setWidth(0);

        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
        rightRenderer.setHorizontalAlignment(JLabel.RIGHT);
        tabelTransaksi.getColumnModel().getColumn(4).setCellRenderer(rightRenderer);

        JButton btnEdit = new JButton("Edit Data");
        JButton btnHapus = new JButton("Hapus Data");
        JPanel panelAksi = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelAksi.add(btnEdit);
        panelAksi.add(btnHapus);

        JPanel panelTabel = new JPanel(new BorderLayout());
        panelTabel.add(new JScrollPane(tabelTransaksi), BorderLayout.CENTER);
        panelTabel.add(panelAksi, BorderLayout.SOUTH);
        panelUtama.add(panelTabel, BorderLayout.CENTER);
        add(panelUtama, BorderLayout.CENTER);

        // Panel Bawah
        JPanel panelRingkasan = new JPanel(new GridLayout(1, 3, 10, 0));
        panelRingkasan.setBorder(new EmptyBorder(10, 15, 15, 15));
        lblTotalMasuk = buatCard("Total Pemasukan", "Rp 0", new Color(39, 174, 96), panelRingkasan);
        lblTotalKeluar = buatCard("Total Pengeluaran", "Rp 0", new Color(192, 57, 43), panelRingkasan);
        lblSaldo = buatCard("Saldo Akhir", "Rp 0", new Color(41, 128, 185), panelRingkasan);
        add(panelRingkasan, BorderLayout.SOUTH);

        btnSimpan.addActionListener(e -> simpanData());
        btnEdit.addActionListener(e -> siapEdit());
        btnHapus.addActionListener(e -> hapusData());
    }

    private JLabel buatCard(String judul, String nilai, Color warna, JPanel parent) {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY), new EmptyBorder(10, 15, 10, 15)));
        panel.setBackground(Color.WHITE);
        JLabel lblJ = new JLabel(judul); lblJ.setForeground(Color.GRAY);
        JLabel lblN = new JLabel(nilai); lblN.setFont(new Font("Segoe UI", Font.BOLD, 22)); lblN.setForeground(warna);
        panel.add(lblJ, BorderLayout.NORTH); panel.add(lblN, BorderLayout.CENTER);
        parent.add(panel);
        return lblN;
    }

    private void simpanData() {
        String keterangan = txtKeterangan.getText();
        String nominalStr = txtNominal.getText();
        String tipe = cbTipe.getSelectedItem().toString();

        if (keterangan.trim().isEmpty() || nominalStr.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Data tidak boleh kosong!");
            return;
        }

        try {
            double nominal = Double.parseDouble(nominalStr);
            if (idTerpilih == 0) {
                String tgl = new SimpleDateFormat("dd-MM-yyyy HH:mm").format(new Date());
                if(dao.insert(new KasMasuk(0, tgl, keterangan, tipe, nominal))) resetForm();
            } else {
                // MENGGUNAKAN TANGGAL ASLI
                if(dao.update(new KasMasuk(idTerpilih, tanggalAsli, keterangan, tipe, nominal))) resetForm();
            }
        } catch (NumberFormatException e) { JOptionPane.showMessageDialog(this, "Nominal salah!"); }
    }

    private void siapEdit() {
        int baris = tabelTransaksi.getSelectedRow();
        if(baris == -1) { JOptionPane.showMessageDialog(this, "Pilih baris!"); return; }

        idTerpilih = (int) tableModel.getValueAt(baris, 0); 
        tanggalAsli = (String) tableModel.getValueAt(baris, 1); // Simpan tanggal lama
        txtKeterangan.setText((String) tableModel.getValueAt(baris, 2));
        cbTipe.setSelectedItem((String) tableModel.getValueAt(baris, 3));
        
        String nom = (String) tableModel.getValueAt(baris, 4);
        txtNominal.setText(nom.replaceAll("[^0-9]", ""));
        btnSimpan.setText("Update Data");
    }

    private void hapusData() {
        int baris = tabelTransaksi.getSelectedRow();
        if(baris != -1 && dao.delete((int) tableModel.getValueAt(baris, 0))) refreshData();
    }

    private void resetForm() {
        txtKeterangan.setText(""); txtNominal.setText("");
        idTerpilih = 0; tanggalAsli = ""; btnSimpan.setText("Simpan Transaksi");
        refreshData();
    }

    private void refreshData() {
        tableModel.setRowCount(0);
        for(KasMasuk t : dao.getAll()) {
            String tanda = t.getTipe().equals("Kas Masuk") ? "+" : "-";
            tableModel.addRow(new Object[]{t.getId(), t.getTanggal(), t.getKeterangan(), t.getTipe(), tanda + formatRupiah(t.getNominal())});
        }
        double masuk = dao.getTotal("Kas Masuk"), keluar = dao.getTotal("Kas Keluar");
        lblTotalMasuk.setText(formatRupiah(masuk));
        lblTotalKeluar.setText(formatRupiah(keluar));
        lblSaldo.setText(formatRupiah(masuk - keluar));
    }

    private String formatRupiah(double n) { return NumberFormat.getCurrencyInstance(new Locale("id", "ID")).format(n); }
}