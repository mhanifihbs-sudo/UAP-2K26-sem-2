public class Motor extends Kendaraan {
    // Atribut tambahan Motor
    private String jenisTransmisi;

    // Constructor
    public Motor(String kode, String nama, double harga, String jenisTransmisi) {
        super(kode, nama, harga); // memanggil constructor parent
        this.jenisTransmisi = jenisTransmisi;
    }

    // Getter & Setter
    public String getJenisTransmisi() {
        return jenisTransmisi;
    }

    public void setJenisTransmisi(String jenis) {
        this.jenisTransmisi = jenis;
    }

    // Override tampilInfo (polymorphism)
    @Override
    public void tampilInfo() {
        String status = isTersedia() ? "Tersedia" : "Tidak Tersedia";
        System.out.printf("[MOTOR] Kode: %-6s | Nama: %-20s | Transmisi: %-6s | Tarif: Rp%,.0f/hari | Status: %s%n",
                getKodeKendaraan(), getNamaKendaraan(), jenisTransmisi, getHargaSewaPerHari(), status);
    }

    // Override hitungBiayaDasar (polymorphism)
    // Jika transmisi "Matik", tambahkan biaya asuransi Rp10.000 per hari
    @Override
    public double hitungBiayaDasar(int lamaSewa) {
        double biayaDasar = lamaSewa * getHargaSewaPerHari();
        if (jenisTransmisi.equalsIgnoreCase("Matik")) {
            biayaDasar += 10000 * lamaSewa;
        }
        return biayaDasar;
    }
}
