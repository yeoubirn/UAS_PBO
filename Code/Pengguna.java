public abstract class Pengguna {
	private String id;
	private String nama;
	private String noHp;

	public Pengguna(String id, String nama, String noHP) {
		this.id = id;
		setNama(nama);
		this.noHp = noHp;
	}
	
	public String getId() {
		return id;
	}
	public String getNama() {
		return nama;
	}
	public String getNoHp() {
		return noHp;
	}
	public void setNama(String nama) {
		if (nama==null || nama.isBlank()) {
			throw new IllegalArgumentException("Nama tidak boleh kosong");
		}
		this.nama = nama;
	}
	
	public abstract String getPeran();
}
	