package model;

public class KasMasuk {
    private int id;
    private String tanggal;
    private String keterangan;
    private String tipe;
    private double nominal;

    // Constructor Kosong
    public KasMasuk() {}

    // Constructor Lengkap
    public KasMasuk(int id, String tanggal, String keterangan, String tipe, double nominal) {
        this.id = id;
        this.tanggal = tanggal;
        this.keterangan = keterangan;
        this.tipe = tipe;
        this.nominal = nominal;
    }

    // Getter dan Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTanggal() { return tanggal; }
    public void setTanggal(String tanggal) { this.tanggal = tanggal; }

    public String getKeterangan() { return keterangan; }
    public void setKeterangan(String keterangan) { this.keterangan = keterangan; }

    public String getTipe() { return tipe; }
    public void setTipe(String tipe) { this.tipe = tipe; }

    public double getNominal() { return nominal; }
    public void setNominal(double nominal) { this.nominal = nominal; }
}