import java.sql.*;
import java.util.*;

public class Anggota extends BaseEntity implements Person {
    private String nama, jabatan, noTelp;

    public Anggota(String nama, String jabatan, String noTelp) {
        this.nama = nama;
        this.jabatan = jabatan;
        this.noTelp = noTelp;
    }

    @Override public String getNamaLengkap() { return this.nama.toUpperCase().trim(); }
    @Override public String getKontak() { return this.noTelp; }
    @Override public String getJabatan() { return this.jabatan; }
    
    @Override
    public void displayInfo() {
        String WHITE = "\u001B[97m";
        String PINK = "\u001B[38;5;218m";
        String RESET = "\u001B[0m";
        
        System.out.printf(PINK + "│ " + WHITE + "%-4d" + PINK + " │ " + WHITE + "%-25s" + PINK + " │ " + WHITE + "%-12s" + PINK + " │ " + WHITE + "%-14s" + PINK + " │\n" + RESET, 
                          this.id, getNamaLengkap(), this.jabatan, this.noTelp);
    }

    @Override public boolean validateData() { return this.nama.length() >= 3; }

    public void simpan() throws SQLException {
        String sql = "INSERT INTO anggota (nama, jabatan, no_telp, tgl_join) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, getNamaLengkap());
            pstmt.setString(2, this.jabatan);
            pstmt.setString(3, this.noTelp);
            pstmt.setDate(4, new java.sql.Date(System.currentTimeMillis()));
            pstmt.executeUpdate();
            System.out.println("\n\u001B[32m[SUCCESS] Anggota berhasil disimpan!\u001B[0m");
        }
    }

    public static List<Anggota> tampilkanSemua() throws SQLException {
        List<Anggota> list = new ArrayList<>();
        String sql = "SELECT * FROM anggota";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Anggota a = new Anggota(rs.getString("nama"), rs.getString("jabatan"), rs.getString("no_telp"));
                a.id = rs.getInt("id_anggota");
                list.add(a);
            }
        }
        return list;
    }
}