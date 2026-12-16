# Sistem Reservasi Hotel dan Layanan Tambahan

Proyek Ujian Akhir Semester (UAS) mata kuliah Pemrograman Berorientasi Objek (PBO) yang mengimplementasikan prinsip dasar OOP, relasi antar-kelas, koleksi objek, serta *design pattern* dalam bahasa pemrograman Java.
Link YouTube: https://youtu.be/YPD_mN4OTDk

---

## Deskripsi Sistem

Aplikasi konsol berbasis Java untuk mengelola operasional reservasi penginapan, mencakup tiga alur bisnis utama:
1. **Pencarian & Pemesanan Kamar (*Booking*):** Pencarian kamar yang tersedia berdasarkan tipe dan tanggal menginap, serta pembuatan data reservasi.
2. **Check-in, Check-out, & Penagihan (*Billing*):** Verifikasi reservasi oleh resepsionis saat tamu tiba, serta kalkulasi total biaya menginap (tarif kamar sesuai tipe × durasi malam + biaya layanan tambahan + pajak) ke dalam *Invoice* saat *check-out*.
3. **Layanan Tambahan & Pembatalan:** Pemesanan layanan ekstra selama menginap (*Laundry*, *Room Service*, *Spa*) serta fitur pembatalan reservasi beserta perhitungan *refund*.

---

## Struktur Proyek & Arsitektur OOP

### 1. Daftar Kelas, Interface, dan Enum
| Kategori | Nama | Peran / Tanggung Jawab |
| :--- | :--- | :--- |
| **Abstract Class** | `Pengguna` | Kelas induk untuk aktor sistem (`id`, `nama`, `noHp`) dengan method abstrak `getPeran()`. |
| | `Kamar` | Kelas induk untuk tipe kamar (`nomor`, `hargaDasar`, `status`) dengan method abstrak `hitungTarif()` dan `getFasilitas()`. |
| | `LayananTambahan` | Kelas induk untuk fasilitas ekstra selama menginap yang mengimplementasikan `Billable`. |
| **Subclass** | `Tamu`, `Resepsionis` | Turunan dari `Pengguna` sesuai peran operasional masing-masing. |
| | `KamarStandard`, `KamarDeluxe`, `KamarSuite` | Turunan dari `Kamar` dengan perhitungan tarif dan fasilitas yang berbeda. |
| | `Laundry`, `RoomService`, `Spa` | Turunan dari `LayananTambahan` dengan tarif masing-masing. |
| **Interface** | `Billable` | Kontrak untuk komponen yang memiliki nilai tagihan (`getBiaya()`). |
| | `Cancellable` | Kontrak untuk transaksi yang dapat dibatalkan (`batalkan()`, `hitungRefund()`). |
| | `NotifikasiListener` | Kontrak untuk penerima pembaruan status reservasi (`onStatusBerubah()`). |
| **Enum** | `StatusKamar` | Status ketersediaan kamar (`TERSEDIA`, `TERISI`, `DIPESAN`, `PERAWATAN`). |
| | `StatusReservasi` | Siklus hidup transaksi reservasi (`DIPESAN`, `CHECK_IN`, `CHECK_OUT`, `DIBATALKAN`). |
| **Service & Model** | `Hotel`, `HotelService` | Mengelola daftar kamar, penyimpanan data tamu/reservasi, dan logika alur bisnis. |
| | `Reservasi`, `Invoice` | Entitas transaksi pemesanan dan rincian tagihan akhir. |
| | `KamarFactory` | *Factory class* untuk instansiasi objek turunan `Kamar`. |
| | `NotifikasiTamu` | *Observer* yang meneruskan notifikasi perubahan status reservasi kepada tamu. |
| | `Main` | *Entry point* aplikasi untuk menjalankan simulasi alur bisnis. |

### 2. Penerapan Konsep PBO
* **Encapsulation:** Seluruh atribut kelas menggunakan modifier `private` dengan validasi input di dalam *setter* dan *constructor* (contoh: harga tidak boleh negatif, nama tidak boleh kosong).
* **Inheritance & Abstract Class:** Pewarisan bertingkat pada hierarki `Pengguna`, `Kamar`, dan `LayananTambahan`.
* **Polymorphism (*Dynamic Dispatch*):** Pemanggilan `hitungTarif(int malam)` pada referensi bertipe `Kamar` dan `getBiaya()` pada antarmuka `Billable` dieksekusi sesuai tipe objek aktual saat *runtime*.
* **Relasi Antar-Kelas:**
  * *Dependency:* `HotelService` bergantung pada `KamarFactory` untuk membuat objek kamar.
  * *Association:* `Reservasi` terhubung dengan `Tamu` dan `Kamar`.
  * *Aggregation:* `Hotel` menampung kumpulan objek `Kamar`.
  * *Composition:* `Reservasi` memiliki komponen `LayananTambahan` dan `Invoice` yang siklus hidupnya terikat pada reservasi tersebut.
* **Collection:** Menggunakan `ArrayList` dan `Map` untuk mengelola daftar kamar, reservasi, layanan tambahan, serta data tamu.
* **Design Pattern:**
  * **Factory Pattern (`KamarFactory`):** Menyentralisasi pembuatan objek `KamarStandard`, `KamarDeluxe`, dan `KamarSuite`.
  * **Observer Pattern (`NotifikasiListener` & `NotifikasiTamu`):** Memberikan notifikasi otomatis kepada tamu setiap kali status reservasi berubah.
