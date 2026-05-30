import java.util.ArrayList;

public class GoDriveRentalSystem {
    // Atribut - menggunakan Collection ArrayList
    private ArrayList<Kendaraan> daftarKendaraan;

    // Constructor
    public GoDriveRentalSystem() {
        this.daftarKendaraan = new ArrayList<>();
    }

    // Tambah kendaraan ke daftar
    public void tambahKendaraan(Kendaraan k) {
        daftarKendaraan.add(k);
        System.out.println("[INFO] Kendaraan berhasil ditambahkan: " + k.getNamaKendaraan() + " (" + k.getKodeKendaraan() + ")");
    }

    // Tampilkan seluruh daftar kendaraan
    public void tampilkanDaftarKendaraan() {
        if (daftarKendaraan.isEmpty()) {
            System.out.println("[INFO] Belum ada kendaraan dalam daftar armada.");
            return;
        }
        System.out.println("\n=== DAFTAR ARMADA GODRIVE ===");
        int no = 1;
        for (Kendaraan k : daftarKendaraan) {
            System.out.print(no + ". ");
            k.tampilInfo(); // polymorphism - memanggil tampilInfo sesuai tipe objek
            no++;
        }
    }

    // Sewa kendaraan berdasarkan kode
    public void sewaKendaraan(String kode, int lamaSewa, boolean isVIP)
            throws KendaraanTidakTersediaException {
        Kendaraan target = cariKendaraan(kode);

        // Validasi: kendaraan tidak ditemukan atau sedang disewa
        if (target == null || !target.isTersedia()) {
            throw new KendaraanTidakTersediaException(
                    "Kendaraan dengan kode " + kode + " gagal disewa. " +
                    "Alasan: Kendaraan sedang disewa atau tidak ditemukan!");
        }

        // Hitung biaya menggunakan polymorphism
        double biayaDasar = target.hitungBiayaDasar(lamaSewa);
        double biayaPerHari = target.getHargaSewaPerHari();
        double totalBiaya = biayaDasar;

        // Diskon VIP 10%
        double diskonVIP = 0;
        if (isVIP) {
            diskonVIP = totalBiaya * 0.10;
            totalBiaya -= diskonVIP;
        }

        // Diskon sewa lebih dari 7 hari (tambahan 5%)
        double diskonLama = 0;
        if (lamaSewa > 7) {
            diskonLama = totalBiaya * 0.05;
            totalBiaya -= diskonLama;
        }

        // Ubah status menjadi tidak tersedia
        target.setTersedia(false);

        // Tampilkan detail transaksi
        System.out.println("\n=== TRANSAKSI SEWA GODRIVE ===");
        System.out.println("Kendaraan Berhasil Disewa!");
        System.out.printf("Unit       : %s (%s)%n", target.getNamaKendaraan(), target.getKodeKendaraan());
        System.out.printf("Lama Sewa  : %d hari%n", lamaSewa);
        System.out.printf("Biaya Dasar Harian : Rp%,.0f%n", biayaPerHari * lamaSewa);

        // Tampilkan info tambahan sesuai jenis kendaraan
        if (target instanceof Mobil) {
            Mobil m = (Mobil) target;
            if (m.getJumlahKursi() > 5) {
                System.out.printf("Tambahan Kursi (>5): Rp 50,000%n");
            }
        } else if (target instanceof Motor) {
            Motor mt = (Motor) target;
            if (mt.getJenisTransmisi().equalsIgnoreCase("Matik")) {
                System.out.printf("Asuransi Matik     : Rp%,.0f%n", 10000.0 * lamaSewa);
            }
        }

        if (isVIP) {
            System.out.printf("Diskon Member VIP (10%%)  : -Rp%,.0f%n", diskonVIP);
        }
        if (lamaSewa > 7) {
            System.out.printf("Diskon Sewa >7 Hari (5%%): -Rp%,.0f%n", diskonLama);
        }

        System.out.println("----------------------------------");
        System.out.printf("TOTAL BIAYA AKHIR: Rp%,.0f%n", totalBiaya);
    }

    // Kembalikan kendaraan berdasarkan kode
    public void kembalikanKendaraan(String kode) {
        Kendaraan target = cariKendaraan(kode);

        if (target == null) {
            System.out.println("[ERROR] Kendaraan dengan kode " + kode + " tidak ditemukan.");
            return;
        }

        if (target.isTersedia()) {
            System.out.println("[INFO] Kendaraan " + target.getNamaKendaraan() +
                    " (" + kode + ") belum disewa, tidak perlu dikembalikan.");
            return;
        }

        target.setTersedia(true);
        System.out.println("[INFO] Kendaraan " + target.getNamaKendaraan() +
                " (" + kode + ") berhasil dikembalikan. Status: Tersedia.");
    }

    // Helper: cari kendaraan berdasarkan kode
    private Kendaraan cariKendaraan(String kode) {
        for (Kendaraan k : daftarKendaraan) {
            if (k.getKodeKendaraan().equalsIgnoreCase(kode)) {
                return k;
            }
        }
        return null;
    }
}
