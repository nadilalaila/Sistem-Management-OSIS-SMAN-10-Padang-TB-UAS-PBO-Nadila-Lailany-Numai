import java.sql.*;

public class Kehadiran extends BaseEntity {
    // Definisi Warna Pastel/Soft Pink
    public static final String PINK_SOFT = "\u001B[38;5;218m";
    public static final String GREEN_SOFT = "\u001B[38;5;121m";
    public static final String YELLOW_SOFT = "\u001B[38;5;229m";
    public static final String RED_SOFT = "\u001B[38;5;210m";
    public static final String RESET = "\u001B[0m";

    public void catatAbsen(int idAnggota, int pilihan) throws SQLException {
        String status;
        String warna;

        // Logika pemilihan status dan warnanya
        switch (pilihan) {
            case 1 -> { status = "HADIR"; warna = GREEN_SOFT; }
            case 2 -> { status = "IZIN";  warna = YELLOW_SOFT; }
            case 3 -> { status = "ALFA";  warna = RED_SOFT; }
            default -> { status = "ALFA"; warna = RED_SOFT; }
        }

        String sql = "INSERT INTO kehadiran (id_anggota, status_hadir) VALUES (?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idAnggota);
            pstmt.setString(2, status);
            pstmt.executeUpdate();
            
            // Tampilan konfirmasi tanpa simbol aneh agar tidak muncul tanda tanya
            System.out.println("\n" + warna + "[BERHASIL] Status " + status + " telah dicatat." + RESET);
        }
    }
}