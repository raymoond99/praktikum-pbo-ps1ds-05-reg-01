package raymundusariel.unguided;

public abstract class TiketBioskop implements ItemTransaksi {
    private String judulFilm;
    private double hargaDasar;
    private int jumlahKursi;

    public TiketBioskop(String judulFilm, double hargaDasar, int jumlahKursi) {
        this.judulFilm = judulFilm;
        this.hargaDasar = hargaDasar;
        this.jumlahKursi = jumlahKursi;
    }

    // Kontrak internal spesifik hierarki tiket
    public abstract double hitungTotalBayar();

    // Mewujudkan kontrak publik ItemTransaksi via delegasi internal
    @Override
    public double getNominalBayar() {
        return hitungTotalBayar();
    }

    @Override
    public abstract String getNamaTransaksi();

    public String getJudulFilm() {
        return this.judulFilm;
    }

    public double getHargaDasar() {
        return this.hargaDasar;
    }

    public int getJumlahKursi() {
        return this.jumlahKursi;
    }
}