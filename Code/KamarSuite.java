public class KamarSuite extends Kamar {
    public KamarSuite(String nomor, double hargaDasar) {
        super(nomor, hargaDasar);
    }

    @Override
    public double hitungTarif(int malam) {
        return getHargaDasar() * 1.5 * malam;   // +50%
    }

    @Override
    public String getFasilitas() { return "AC, TV, ruang tamu, bathtub, sarapan, lounge"; }
}