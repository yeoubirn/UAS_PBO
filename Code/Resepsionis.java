public class Resepsionis extends Pengguna {
	private String shift;

	public Resepsionis(String id, String nama, String noHp, String shift) {
		super(id, nama, noHp);
		this.shift = shift;
	}

	public String getShift() {
		return shift;
	}

	public String getPeran() {
		return "Resepsionis";
	}

	public boolean verifikasiReservasi(Reservasi r) {
        	return r.getStatus() == StatusReservasi.DIPESAN;
    	}
}