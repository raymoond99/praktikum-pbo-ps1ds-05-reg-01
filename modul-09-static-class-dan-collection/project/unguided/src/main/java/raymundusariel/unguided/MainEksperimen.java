package raymundusariel.unguided;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainEksperimen {
    private static final double BATAS_MINIMAL_AKURASI = 0.85;
    private static final String MODEL_DICARI = "KNN";

    public static void main(String[] args) {
        List<ModelEksperimen> daftarEksperimen = inisialisasiData();

        System.out.println("Jumlah eksperimen: " + ModelEksperimen.getJumlahEksperimen());

        Collections.sort(daftarEksperimen);
        cetakDaftarModel("\nSorted by akurasi", daftarEksperimen);

        daftarEksperimen.sort(new WaktuTrainingComparator());
        cetakDaftarModel("\nSorted by waktu training", daftarEksperimen);

        List<ModelEksperimen> modelAkurasiTinggi = filterByAkurasiMinimal(daftarEksperimen, BATAS_MINIMAL_AKURASI);
        cetakDaftarModel("\nModel dengan akurasi minimal " + BATAS_MINIMAL_AKURASI, modelAkurasiTinggi);

        System.out.println("\nPencarian model " + MODEL_DICARI);
        ModelEksperimen hasilPencarian = cariModelByNama(daftarEksperimen, MODEL_DICARI);
        System.out.println(hasilPencarian);
    }

    private static List<ModelEksperimen> inisialisasiData() {
        List<ModelEksperimen> list = new ArrayList<>();
        list.add(new ModelEksperimen("Logistic Regression", 0.82, 12));
        list.add(new ModelEksperimen("Random Forest", 0.91, 45));
        list.add(new ModelEksperimen("SVM", 0.87, 60));
        list.add(new ModelEksperimen("KNN", 0.79, 5));
        list.add(new ModelEksperimen("Decision Tree", 0.84, 8));
        return list;
    }

    private static List<ModelEksperimen> filterByAkurasiMinimal(List<ModelEksperimen> daftar, double batasAkurasi) {
        return daftar.stream()
                     .filter(model -> model.getAkurasi() >= batasAkurasi)
                     .toList();
    }

    private static ModelEksperimen cariModelByNama(List<ModelEksperimen> daftar, String namaTarget) {
        return daftar.stream()
                     .filter(model -> model.getNama().equalsIgnoreCase(namaTarget))
                     .findFirst()
                     .orElse(null);
    }

    private static void cetakDaftarModel(String header, List<ModelEksperimen> daftar) {
        System.out.println(header);
        daftar.forEach(System.out::println);
    }
}