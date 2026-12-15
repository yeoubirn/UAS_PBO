import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class Reservasi implements Cancellable, Billable {
    private String kodeReservasi;
    private Tamu tamu;                       // association
    private Kamar kamar;                     // association
    private LocalDate tanggalMasuk;
    private LocalDate tanggalKeluar;
    private StatusReservasi status;
    private ArrayList<LayananTambahan> daftarLayanan = new ArrayList<>();       // composition
    private ArrayList<NotifikasiListener> listeners = new ArrayList<>();        // observer
    private Invoice invoice;                 // composition, 0..1

    public Reservasi(String kodeReservasi, Tamu tamu, Kamar kamar,
                     LocalDate tanggalMasuk, LocalDate tanggalKeluar) {
        if (!tanggalKeluar.isAfter(tanggalMasuk)) {
            throw new IllegalArgumentException("Tanggal keluar harus setelah tanggal masuk");
        }
        if (kamar.getStatus() != StatusKamar.TERSEDIA) {
            throw new IllegalStateException("Kamar " + kamar.getNomor() + " tidak tersedia");
        }
        this.kodeReservasi = kodeReservasi;
        this.tamu = tamu;
        this.kamar = kamar;
        this.tanggalMasuk = tanggalMasuk;
        this.tanggalKeluar = tanggalKeluar;
        this.status = StatusReservasi.DIPESAN;
        kamar.setStatus(StatusKamar.DIPESAN);
    }

    // ---------- getter ----------
    public String getKodeReservasi() { return kodeReservasi; }
    public Tamu getTamu() { return tamu; }
    public Kamar getKamar() { return kamar; }
    public StatusReservasi getStatus() { return status; }
    public Invoice getInvoice() { return invoice; }
    public void setInvoice(Invoice invoice) { this.invoice = invoice; }

    public int hitungMalam() {
        return (int) ChronoUnit.DAYS.between(tanggalMasuk, tanggalKeluar);
    }

    // ---------- layanan tambahan ----------
    public void tambahLayanan(LayananTambahan layanan) {
        if (status != StatusReservasi.CHECK_IN) {
            throw new IllegalStateException("Layanan hanya bisa dipesan saat tamu check-in");
        }
        daftarLayanan.add(layanan);
    }

    // ---------- Observer ----------
    public void tambahListener(NotifikasiListener l) {
        listeners.add(l);
    }

    public void ubahStatus(StatusReservasi statusBaru) {
        this.status = statusBaru;

        // sinkronkan status kamar
        switch (statusBaru) {
            case CHECK_IN:
                kamar.setStatus(StatusKamar.TERISI);
                break;
            case CHECK_OUT:
            case DIBATALKAN:
                kamar.setStatus(StatusKamar.TERSEDIA);
                break;
            default:
                break;
        }

        // beri tahu semua listener
        for (NotifikasiListener l : listeners) {
            l.onStatusBerubah(this);
        }
    }

    // ---------- Cancellable ----------
    @Override
    public void batalkan() {
        if (status != StatusReservasi.DIPESAN) {
            throw new IllegalStateException("Hanya reservasi berstatus DIPESAN yang bisa dibatalkan");
        }
        ubahStatus(StatusReservasi.DIBATALKAN);
    }

    @Override
    public double hitungRefund() {
        long hariSebelum = ChronoUnit.DAYS.between(LocalDate.now(), tanggalMasuk);
        double persen;
        if (hariSebelum >= 3) {
            persen = 1.0;       // refund penuh
        } else if (hariSebelum >= 1) {
            persen = 0.5;       // refund setengah
        } else {
            persen = 0.0;       // tidak ada refund
        }
        return kamar.hitungTarif(hitungMalam()) * persen;
    }

    // ---------- Billable ----------
    @Override
    public double getBiaya() {
        double total = kamar.hitungTarif(hitungMalam());   // polymorphism
        for (LayananTambahan l : daftarLayanan) {
            total += l.getBiaya();                          // polymorphism
        }
        return total;
    }
}