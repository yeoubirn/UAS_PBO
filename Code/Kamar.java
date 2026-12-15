public abstract class Kamar {
    private String nomor;
    private double hargaDasar;
    private StatusKamar status;

    public Kamar(String nomor, double hargaDasar) {
        this.nomor = nomor;
        setHargaDasar(hargaDasar);
        this.status = StatusKamar.TERSEDIA;   // default saat kamar dibuat
    }

    public String getNomor() { return nomor; }
    public double getHargaDasar() { return hargaDasar; }
    public StatusKamar getStatus() { return status; }

    public void setStatus(StatusKamar status) { this.status = status; }

    public void setHargaDasar(double hargaDasar) {
        if (hargaDasar < 0) {
            throw new IllegalArgumentException("Harga tidak boleh negatif");
        }
        this.hargaDasar = hargaDasar;
    }

    public abstract double hitungTarif(int malam);
    public abstract String getFasilitas();
}