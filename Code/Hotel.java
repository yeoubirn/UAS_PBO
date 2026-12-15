import java.time.LocalDate;
import java.util.ArrayList;

public class Hotel {
    private String nama;
    private ArrayList<Kamar> daftarKamar = new ArrayList<>();   // aggregation

    public Hotel(String nama) {
        this.nama = nama;
    }

    public String getNama() { return nama; }

    public void tambahKamar(Kamar kamar) {
        daftarKamar.add(kamar);
    }

    public ArrayList<Kamar> cariKamarTersedia(String tipe, LocalDate masuk, LocalDate keluar) {
        ArrayList<Kamar> hasil = new ArrayList<>();
        String namaKelas = "Kamar" + tipe;   // "deluxe" -> "KamarDeluxe"
        for (Kamar k : daftarKamar) {
            if (k.getStatus() == StatusKamar.TERSEDIA
                    && k.getClass().getSimpleName().equalsIgnoreCase(namaKelas)) {
                hasil.add(k);
            }
        }
        return hasil;
    }
}