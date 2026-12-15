import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        LocalDate hariIni = LocalDate.now();

        Hotel hotel = new Hotel("Hotel Surya");
        HotelService service = new HotelService(hotel);
        service.tambahKamar("standard", "101", 400000);
        service.tambahKamar("deluxe", "201", 500000);
        service.tambahKamar("suite", "301", 800000);

        Tamu budi = new Tamu("T01", "Budi", "08123456789", "budi@mail.com");
        Tamu siti = new Tamu("T02", "Siti", "08111222333", "siti@mail.com");
        Resepsionis rina = new Resepsionis("R01", "Rina", "08987654321", "Pagi");

        // ===== Alur 1: booking, check-in, layanan, check-out =====
        System.out.println("--- Alur 1: booking sampai check-out ---");
        Reservasi r1 = service.buatReservasi(budi, "suite",
                hariIni.plusDays(5), hariIni.plusDays(8));      // 3 malam
        System.out.println("Reservasi " + r1.getKodeReservasi()
                + " untuk kamar " + r1.getKamar().getNomor());

        service.checkIn(r1.getKodeReservasi(), rina);
        service.pesanLayanan(r1.getKodeReservasi(), new Spa(2));
        service.pesanLayanan(r1.getKodeReservasi(), new Laundry(2));

        Invoice inv = service.checkOut(r1.getKodeReservasi());
        System.out.println(inv.cetak());

        // ===== Alur 2: kamar penuh dan pembatalan =====
        System.out.println("--- Alur 2: kamar penuh dan pembatalan ---");
        Reservasi r2 = service.buatReservasi(budi, "deluxe",
                hariIni.plusDays(5), hariIni.plusDays(7));      // 2 malam
        System.out.println("Reservasi " + r2.getKodeReservasi()
                + " untuk kamar " + r2.getKamar().getNomor());

        try {
            service.buatReservasi(siti, "deluxe",
                    hariIni.plusDays(5), hariIni.plusDays(7));
        } catch (IllegalStateException e) {
            System.out.println("Gagal: " + e.getMessage());
        }

        double refund = service.batalkanReservasi(r2.getKodeReservasi());
        System.out.println("Refund: Rp" + refund);
    }
}