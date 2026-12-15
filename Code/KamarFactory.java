public class KamarFactory {
    public static Kamar buat(String tipe, String nomor, double harga) {
        switch (tipe.toUpperCase()) {
            case "STANDARD":
                return new KamarStandard(nomor, harga);
            case "DELUXE":
                return new KamarDeluxe(nomor, harga);
            case "SUITE":
                return new KamarSuite(nomor, harga);
            default:
                throw new IllegalArgumentException("Tipe kamar tidak dikenal: " + tipe);
        }
    }
}