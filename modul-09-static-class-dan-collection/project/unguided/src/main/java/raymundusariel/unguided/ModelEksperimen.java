package raymundusariel.unguided;

public class ModelEksperimen implements Comparable<ModelEksperimen> {
    private final String nama;
    private final double akurasi;
    private final int waktu;
    private static int jumlahEksperimen = 0;

    public ModelEksperimen(String nama, double akurasi, int waktu) {
        this.nama = nama;
        this.akurasi = akurasi;
        this.waktu = waktu;
        jumlahEksperimen++;
    }

    public String getNama() {
        return nama;
    }

    public double getAkurasi() {
        return akurasi;
    }

    public int getWaktu() {
        return waktu;
    }

    public static int getJumlahEksperimen() {
        return jumlahEksperimen;
    }

    @Override
    public String toString() {
        return String.format("Model=%s, akurasi=%.2f, waktu=%d detik", nama, akurasi, waktu);
    }

    @Override
    public int compareTo(ModelEksperimen other) {
        // Urutan default: akurasi tertinggi ke terendah (descending)
        return Double.compare(other.akurasi, this.akurasi);
    }
}