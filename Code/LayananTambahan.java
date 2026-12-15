public abstract class LayananTambahan implements Billable {
    private String nama;
    private double tarif;
    private int jumlah;

    public LayananTambahan(String nama, double tarif, int jumlah) {
        this.nama = nama;
        setTarif(tarif);
        setJumlah(jumlah);
    }

    public String getNama() { return nama; }
    public double getTarif() { return tarif; }
    public int getJumlah() { return jumlah; }

    public void setTarif(double tarif) {
        if (tarif < 0) {
            throw new IllegalArgumentException("Tarif tidak boleh negatif");
        }
        this.tarif = tarif;
    }

    public void setJumlah(int jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah harus lebih dari 0");
        }
        this.jumlah = jumlah;
    }

    @Override
    public double getBiaya() {
        return tarif * jumlah;
    }
}