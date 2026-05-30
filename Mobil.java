public class Mobil extends Kendaraan {
    // Atribut tambahan Mobil
    private int jumlahKursi;

    // Constructor
    public Mobil(String kode, String nama, double harga, int jumlahKursi) {
        super(kode, nama, harga); // memanggil constructor parent
        this.jumlahKursi = jumlahKursi;
    }

    // Getter & Setter
    public int getJumlahKursi() {
        return jumlahKursi;
    }

    public void setJumlahKursi(int jumlah) {
        this.jumlahKursi = jumlah;
    }

    // Override tampilInfo (polymorphism)
    @Override
    public void tampilInfo() {
        String status = isTersedia() ? "Tersedia" : "Tidak Tersedia";
        System.out.printf("[MOBIL] Kode: %-6s | Nama: %-20s | Kursi: %-2d | Tarif: Rp%,.0f/hari | Status: %s%n",
                getKodeKendaraan(), getNamaKendaraan(), jumlahKursi, getHargaSewaPerHari(), status);
    }

    // Override hitungBiayaDasar (polymorphism)
    // Jika jumlahKursi > 5, tambahkan biaya perawatan sebesar Rp50.000
    @Override
    public double hitungBiayaDasar(int lamaSewa) {
        double biayaDasar = lamaSewa * getHargaSewaPerHari();
        if (jumlahKursi > 5) {
            biayaDasar += 50000;
        }
        return biayaDasar;
    }
}
