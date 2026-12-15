import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class HotelService {
    private Hotel hotel;
    private ArrayList<Reservasi> daftarReservasi = new ArrayList<>();
    private Map<String, Tamu> daftarTamu = new HashMap<>();
    private int counterReservasi = 0;

    public HotelService(Hotel hotel) {
        this.hotel = hotel;
    }

    // dependency ke KamarFactory
    public void tambahKamar(String tipe, String nomor, double harga) {
        hotel.tambahKamar(KamarFactory.buat(tipe, nomor, harga));
    }

    // ===== Alur 1: booking =====
    public Reservasi buatReservasi(Tamu tamu, String tipe,
                                   LocalDate masuk, LocalDate keluar) {
        daftarTamu.put(tamu.getId(), tamu);

        ArrayList<Kamar> tersedia = hotel.cariKamarTersedia(tipe, masuk, keluar);
        if (tersedia.isEmpty()) {
            throw new IllegalStateException("Tidak ada kamar " + tipe + " yang tersedia");
        }

        counterReservasi++;
        String kode = String.format("RSV-%03d", counterReservasi);
        Reservasi r = new Reservasi(kode, tamu, tersedia.get(0), masuk, keluar);
        r.tambahListener(new NotifikasiTamu(tamu));   // pasang observer
        daftarReservasi.add(r);
        return r;
    }

    // ===== Alur 2: check-in, layanan, check-out + billing =====
    public void checkIn(String kode, Resepsionis resepsionis) {
        Reservasi r = cariReservasi(kode);
        if (!resepsionis.verifikasiReservasi(r)) {
            throw new IllegalStateException("Reservasi " + kode + " tidak valid untuk check-in");
        }
        r.ubahStatus(StatusReservasi.CHECK_IN);
    }

    public void pesanLayanan(String kode, LayananTambahan layanan) {
        cariReservasi(kode).tambahLayanan(layanan);
    }

    public Invoice checkOut(String kode) {
        Reservasi r = cariReservasi(kode);
        if (r.getStatus() != StatusReservasi.CHECK_IN) {
            throw new IllegalStateException("Reservasi " + kode + " belum check-in");
        }
        r.ubahStatus(StatusReservasi.CHECK_OUT);
        Invoice invoice = new Invoice("INV-" + kode, r.getBiaya());
        r.setInvoice(invoice);
        return invoice;
    }

    // ===== Alur 3: pembatalan + refund =====
    public double batalkanReservasi(String kode) {
        Reservasi r = cariReservasi(kode);
        double refund = r.hitungRefund();
        r.batalkan();            // melempar exception kalau status bukan DIPESAN
        return refund;
    }

    private Reservasi cariReservasi(String kode) {
        for (Reservasi r : daftarReservasi) {
            if (r.getKodeReservasi().equals(kode)) {
                return r;
            }
        }
        throw new IllegalArgumentException("Reservasi tidak ditemukan: " + kode);
    }
}