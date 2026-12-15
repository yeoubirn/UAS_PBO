public class NotifikasiTamu implements NotifikasiListener {
    private Tamu tamu;

    public NotifikasiTamu(Tamu tamu) {
        this.tamu = tamu;
    }

    @Override
    public void onStatusBerubah(Reservasi r) {
        System.out.println("[Notifikasi] " + tamu.getNama()
            + ": reservasi " + r.getKodeReservasi()
            + " sekarang " + r.getStatus());
    }
}