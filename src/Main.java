import java.util.*;

public class Main {
    public static final String PINK_SOFT = "\u001B[38;5;218m";
    public static final String PINK_BOLD = "\u001B[1;38;5;218m";
    public static final String RED_BOLD = "\u001B[1;31m"; // Warna Merah Tebal
    public static final String RESET = "\u001B[0m";
    public static final String GREEN = "\u001B[32m";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // --- BAGIAN LOGIN ---
        System.out.println(PINK_SOFT + "╔" + "═".repeat(40) + "╗");
        System.out.println("║" + PINK_BOLD + "         LOGIN SYSTEM MANAGEMENT        " + PINK_SOFT + "║");
        System.out.println("╚" + "═".repeat(40) + "╝" + RESET);
        
        boolean authenticated = false;
        int percobaan = 0;

        while (!authenticated && percobaan < 3) {
            System.out.print(PINK_BOLD + " Username : " + RESET);
            String user = sc.nextLine();
            System.out.print(PINK_BOLD + " Password : " + RESET);
            String pass = sc.nextLine();

            if (user.equals("osissmanten") && pass.equals("admin123")) {
                authenticated = true;
                System.out.println(GREEN + "\n[SUCCESS] Login Berhasil! Selamat datang Pengurus." + RESET);
            } else {
                percobaan++;
                System.out.println(RED_BOLD + "[FAILED] Akses Ditolak! (Sisa percobaan: " + (3 - percobaan) + ")" + RESET);
            }
        }

        if (!authenticated) {
            System.out.println(RED_BOLD + "\nTerlalu banyak percobaan salah. Program berhenti." + RESET);
            return; 
        }

        // --- BAGIAN MENU UTAMA ---
        boolean running = true;
        while (running) {
            try {
                // SLOGAN DI TENGAH (CENTER ALIGNMENT) DI ATAS TABEL
                System.out.println("\n" + RED_BOLD + "                 SMANTEN PATEN PATEN PATEN" + RESET);
                
                // MENU UTAMA (BINGKAI PINK)
                System.out.println(PINK_SOFT + "╔" + "═".repeat(63) + "╗");
                System.out.println("║" + PINK_BOLD + "            SYSTEM MANAGEMENT OSIS SMAN 10 PADANG              " + PINK_SOFT + "║");
                System.out.println("╠" + "═".repeat(63) + "╣");
                System.out.println("║ [1] Registrasi Anggota Baru                                   ║");
                System.out.println("║ [2] Tampilkan Daftar Pengurus                                 ║");
                System.out.println("║ [3] Analisis & Simpan Anggaran Proker                         ║");
                System.out.println("║ [4] Presensi Rapat (Hadir/Izin/Alfa)                          ║");
                System.out.println("║ [5] Keluar                                                    ║");
                System.out.println("╚" + "═".repeat(63) + "╝" + RESET);
                System.out.print(PINK_SOFT + " Pilih Opsi > " + RESET);

                int menu = Integer.parseInt(sc.nextLine());

                switch (menu) {
                    case 1 -> {
                        System.out.println("\n" + PINK_BOLD + "─── FORM REGISTRASI ───" + RESET);
                        System.out.print(" Nama    : "); String n = sc.nextLine();
                        System.out.print(" Jabatan : "); String j = sc.nextLine();
                        System.out.print(" No.Telp : "); String h = sc.nextLine();
                        new Anggota(n, j, h).simpan();
                    }
                    case 2 -> {
                        System.out.println("\n" + PINK_SOFT + "┌──────┬───────────────────────────┬──────────────┬────────────────┐");
                        System.out.printf("│ %-4s │ %-25s │ %-12s │ %-14s │\n", "ID", "NAMA PENGURUS", "JABATAN", "KONTAK");
                        System.out.println("├──────┼───────────────────────────┼──────────────┼────────────────┤");
                        List<Anggota> list = Anggota.tampilkanSemua();
                        if (list.isEmpty()) {
                            System.out.printf("│ %-63s │\n", "                DATA PENGURUS MASIH KOSONG                     ");
                        } else {
                            for (Anggota a : list) a.displayInfo();
                        }
                        System.out.println("└──────┴───────────────────────────┴──────────────┴────────────────┘" + RESET);
                    }
                    case 3 -> {
                        System.out.println("\n" + PINK_BOLD + "─── ANGGARAN PROKER ───" + RESET);
                        System.out.print(" Nama Proker : "); String keg = sc.nextLine();
                        System.out.print(" Anggaran    : Rp "); double dana = Double.parseDouble(sc.nextLine());
                        Kegiatan k = new Kegiatan(keg, dana);
                        k.simpanKeDatabase();
                        System.out.println("\n" + PINK_SOFT + "·".repeat(52));
                        System.out.printf(" %-22s : Rp %,.2f\n", "Dana Cadangan (10%)", k.hitungDanaCadangan());
                        System.out.printf(" %-22s : Rp %,.2f\n", "Total Anggaran", k.hitungTotal());
                        System.out.println("·".repeat(52) + RESET);
                    }
                    case 4 -> {
                        System.out.println("\n" + PINK_BOLD + "─── PRESENSI RAPAT ───" + RESET);
                        System.out.print(" Masukkan ID Anggota : "); int id = Integer.parseInt(sc.nextLine());
                        System.out.println("\n Pilih Status Kehadiran:");
                        System.out.println(PINK_SOFT + " [1]" + "\u001B[32m HADIR" + RESET);
                        System.out.println(PINK_SOFT + " [2]" + "\u001B[33m IZIN" + RESET);
                        System.out.println(PINK_SOFT + " [3]" + "\u001B[31m ALFA" + RESET);
                        
                        System.out.print("\n" + PINK_SOFT + " Pilih (1-3) = " + RESET);
                        int pil = Integer.parseInt(sc.nextLine());
                        new Kehadiran().catatAbsen(id, pil);
                    }
                    case 5 -> {
                        System.out.println("\n" + PINK_SOFT + "─".repeat(65));
                        System.out.println("\u001B[36m  Akses sistem ditutup. Terima kasih atas dedikasinya hari ini,");
                        System.out.println("  Pengurus Hebat. Selamat beristirahat!\u001B[0m");
                        System.out.println(PINK_SOFT + "─".repeat(65) + RESET);
                        running = false;
                    }
                }
            } catch (Exception e) {
                System.out.println("\n\u001B[31m[ERROR] Input tidak valid!\u001B[0m");
            }
        }
    }
}