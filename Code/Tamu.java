public class Tamu extends Pengguna {
	private String email;
	
	public Tamu(String id, String nama, String noHp, String email) {
		super(id, nama, noHp);
		this.email = email;
	}

	public String getEmail() {
		return email;
	}
	
	@Override
	public String getPeran() {
		return "Tamu";
	}
}