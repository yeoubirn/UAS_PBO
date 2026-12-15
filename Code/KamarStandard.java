public class KamarStandard extends Kamar {
    public KamarStandard(String nomor, double hargaDasar) {
        super(nomor, hargaDasar);
    }

    @Override
    public double hitungTarif(int malam) {
        return getHargaDasar() * malam;
    }

    @Override
    public String getFasilitas() { return "AC, TV, kamar mandi dalam"; }
}