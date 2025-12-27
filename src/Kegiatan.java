import java.sql.*;

public class Kegiatan extends BaseEntity {
    private String namaKegiatan;
    private double anggaranDasar;

    public Kegiatan(String nama, double anggaran) {
        this.namaKegiatan = nama;
        this.anggaranDasar = anggaran;
    }

    public double hitungDanaCadangan() { return this.anggaranDasar * 0.10; }
    public double hitungTotal() { return this.anggaranDasar + hitungDanaCadangan(); }

    public void simpanKeDatabase() throws SQLException {
        String sql = "INSERT INTO kegiatan (nama_kegiatan, tgl_input, anggaran_dasar, total_anggaran) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, this.namaKegiatan.toUpperCase());
            pstmt.setDate(2, new java.sql.Date(System.currentTimeMillis()));
            pstmt.setDouble(3, this.anggaranDasar);
            pstmt.setDouble(4, hitungTotal());
            pstmt.executeUpdate();
            System.out.println("\n\u001B[32m[SUCCESS] Proker berhasil disimpan ke SQL!\u001B[0m");
        }
    }
}