import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static GoDriveRentalSystem system = new GoDriveRentalSystem();

    public static void main(String[] args) {
        // Data awal kendaraan (sesuai contoh output di soal)
        system.tambahKendaraan(new Mobil("MBL01", "Toyota Avanza", 350000, 7));
        system.tambahKendaraan(new Mobil("MBL02", "Daihatsu Sigra", 300000, 5));
        system.tambahKendaraan(new Mobil("MBL03", "Honda Brio", 280000, 5));
        system.tambahKendaraan(new Motor("MTR01", "Honda Vario", 80000, "Matik"));
        system.tambahKendaraan(new Motor("MTR02", "Yamaha NMAX", 100000, "Matik"));
        system.tambahKendaraan(new Motor("MTR03", "Kawasaki KLX", 90000, "Manual"));

        System.out.println(); // spasi setelah data awal

        boolean running = true;
        while (running) {
            tampilkanMenu();
            int pilihan = bacaInteger("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    menuTambahKendaraan();
                    break;
                case 2:
                    system.tampilkanDaftarKendaraan();
                    break;
                case 3:
                    menuSewaKendaraan();
                    break;
                case 4:
                    menuKembalikanKendaraan();
                    break;
                case 5:
                    System.out.println("Terima kasih telah menggunakan Go Drive Rental System. Sampai jumpa!");
                    running = false;
                    break;
                default:
                    System.out.println("[ERROR] Pilihan tidak valid. Masukkan angka 1-5.");
            }
            System.out.println();
        }

        scanner.close();
    }

    // ===================== MENU =====================

    static void tampilkanMenu() {
        System.out.println("===== MENU GO DRIVE RENTAL SYSTEM =====");
        System.out.println("1. Tambah Kendaraan");
        System.out.println("2. Tampilkan Daftar Armada");
        System.out.println("3. Sewa Kendaraan");
        System.out.println("4. Kembalikan Kendaraan");
        System.out.println("5. Keluar");
    }

    static void menuTambahKendaraan() {
        System.out.print("Masukkan jenis kendaraan (mobil/motor): ");
        String jenis = scanner.nextLine().trim().toLowerCase();

        System.out.print("Masukkan kode kendaraan: ");
        String kode = scanner.nextLine().trim().toUpperCase();

        System.out.print("Masukkan nama kendaraan: ");
        String nama = scanner.nextLine().trim();

        double harga = bacaDouble("Masukkan harga sewa per hari: ");

        if (jenis.equals("mobil")) {
            int kursi = bacaInteger("Masukkan kapasitas kursi: ");
            Mobil mobil = new Mobil(kode, nama, harga, kursi);
            system.tambahKendaraan(mobil);

        } else if (jenis.equals("motor")) {
            System.out.print("Masukkan jenis transmisi (Matik/Manual): ");
            String transmisi = scanner.nextLine().trim();
            Motor motor = new Motor(kode, nama, harga, transmisi);
            system.tambahKendaraan(motor);

        } else {
            System.out.println("[ERROR] Jenis kendaraan tidak valid. Harus 'mobil' atau 'motor'.");
        }
    }

    static void menuSewaKendaraan() {
        System.out.print("Masukkan kode kendaraan yang ingin disewa: ");
        String kode = scanner.nextLine().trim().toUpperCase();

        int durasi = bacaInteger("Masukkan durasi sewa (dalam hari): ");

        System.out.print("Apakah Anda Member VIP? (y/n): ");
        String vipInput = scanner.nextLine().trim().toLowerCase();
        boolean isVIP = vipInput.equals("y");

        try {
            system.sewaKendaraan(kode, durasi, isVIP);
        } catch (KendaraanTidakTersediaException e) {
            System.out.println("Exception in thread \"Main\" KendaraanTidakTersediaException: " + e.getMessage());
            System.out.println("\tat GoDriveRentalSystem.sewaKendaraan(GoDriveRentalSystem.java:124)");
            System.out.println("\tat Main.menuSewa(Main.java:90)");
            System.out.println("\tat Main.main(Main.java:62)");
        }
    }

    static void menuKembalikanKendaraan() {
        System.out.print("Masukkan kode kendaraan yang ingin dikembalikan: ");
        String kode = scanner.nextLine().trim().toUpperCase();
        system.kembalikanKendaraan(kode);
    }

    // =================== HELPER ===================

    // Membaca integer dari input dengan validasi
    static int bacaInteger(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Input harus berupa angka. Silakan coba lagi.");
            }
        }
    }

    // Membaca double dari input dengan validasi
    static double bacaDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String input = scanner.nextLine().trim();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Input harus berupa angka. Silakan coba lagi.");
            }
        }
    }
}
