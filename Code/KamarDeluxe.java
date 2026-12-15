public class KamarDeluxe extends Kamar {
    public KamarDeluxe(String nomor, double hargaDasar) {
        super(nomor, hargaDasar);
    }

    @Override
    public double hitungTarif(int malam) {
        return getHargaDasar() * 1.2 * malam;   // +20%
    }

    @Override
    public String getFasilitas() { return "AC, TV, bathtub, sarapan"; }
}