package raymundusariel.unguided;

public class Main {
    public static void main(String[] args) {
        // [Uji Proteksi Abstraksi]
        // TiketBioskop testAbstract = new TiketBioskop("Inception", 50000, 1);

        // 1. Inisialisasi kasir via static method interface
        ItemTransaksi.catatLogKasir("Membuka transaksi baru untuk Pelanggan #042.");

        // 2. Inisiasi entitas transaksi heterogen
        ItemTransaksi reguler = new TiketReguler("Interstellar", 40000.0, 2, 3);
        ItemTransaksi vip = new TiketVIP("Dune: Part Two", 60000.0, 2, 25000.0);
        ItemTransaksi snack = new PaketSnack("Combo Popcorn Caramel + 2 Soda", 1, 55000.0);

        // 3. Polimorfisme heterogen menggunakan array statis
        ItemTransaksi[] keranjangBelanja = { reguler, vip, snack };

        System.out.println("=== DAFTAR TRANSAKSI BIOSKOP ===");

        // 4. Proses checkout & akumulasi total (tanpa baris kosong tambahan)
        double totalTransaksi = 0.0;
        for (ItemTransaksi item : keranjangBelanja) {
            item.cetakRincianItem();
            totalTransaksi += item.getNominalBayar();
        }

        // 5. Penutupan transaksi
        System.out.println("-------------------------------------------------------------");
        System.out.println("TOTAL TRANSAKSI : Rp" + totalTransaksi);
        System.out.println("=============================================================");
        ItemTransaksi.catatLogKasir("Transaksi #042 selesai diproses.");
    }
}