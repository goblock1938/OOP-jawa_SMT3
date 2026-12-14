# Sistem Reservasi Perjalanan

## Deskripsi

Program Java berbasis console untuk katalog paket perjalanan, reservasi perjalanan, pembayaran simulasi, pembatalan reservasi yang belum dibayar, notifikasi, dan bukti pembayaran.

### Alur bisnis

1. **Melihat katalog:** menampilkan paket wisata dan transportasi dari koleksi katalog.
2. **Membuat reservasi:** pelanggan memilih satu atau beberapa paket beserta jumlahnya; sistem menghitung total dan membuat reservasi berstatus `MENUNGGU_PEMBAYARAN`.
3. **Membayar reservasi:** salah satu strategi Transfer Bank, E-Wallet, atau QRIS memproses pembayaran simulasi; reservasi menjadi `LUNAS` dan bukti dapat dicetak.
4. **Membatalkan reservasi:** reservasi yang belum dibayar dapat dibatalkan. Reservasi lunas atau yang telah dibatalkan tidak dapat diproses kembali.

Pembayaran bersifat simulasi lokal; program tidak terhubung ke bank, QRIS, atau dompet elektronik sungguhan.

## Desain dan konsep OOP

- `PaketPerjalanan` adalah abstract class. `PaketWisata` menghitung harga per peserta, sedangkan `PaketTransportasi` menghitung jarak dikali tarif per kilometer. Pemanggilan `hitungHarga` pada referensi superclass menunjukkan dynamic dispatch.
- `MetodePembayaran` dan `Notifikasi` adalah interface. Tiga metode pembayaran menerapkan strategi pemrosesan masing-masing; layanan menerima interface, bukan mengunci implementasi.
- Enkapsulasi diterapkan melalui field `private`, validasi konstruktor, dan getter array yang mengembalikan salinan array internal.
- Paket, item reservasi, dan riwayat reservasi disimpan dalam array Java (`Tipe[]`). Setiap pilihan pemesanan dibuat sebagai objek `PilihanPaket` yang menyimpan kode paket dan jumlahnya; pencarian berdasarkan kode dilakukan dengan perulangan sederhana.
- Panjang array tidak berubah setelah dibuat. Saat reservasi baru ditambahkan, layanan membuat array baru yang lebih besar dengan `Arrays.copyOf`, lalu menaruh reservasi baru di elemen terakhir. Getter array mengembalikan salinan agar pemanggil tidak dapat mengganti isi array milik sistem.
- Relasi: katalog mengagregasi paket; reservasi berkomposisi dari item reservasi; item merujuk paket katalog; reservasi berasosiasi dengan pelanggan; layanan bergantung pada katalog, pembayaran, dan notifikasi.
- **Strategy pattern** diterapkan pada `MetodePembayaran`: strategi dapat diganti saat pemanggilan `bayar` tanpa mengubah proses reservasi.
- Diagram class lengkap :

```mermaid
classDiagram
    class PaketPerjalanan {
        <<abstract>>
        -String kode
        -String nama
        +hitungHarga(int) BigDecimal
        #getHargaPerUnit() BigDecimal*
        +getDetail() String*
    }
    class PaketWisata {
        -String destinasi
        -int durasiHari
        -BigDecimal hargaPerOrang
    }
    class PaketTransportasi {
        -String asal
        -String tujuan
        -BigDecimal jarakKm
        -BigDecimal tarifPerKm
    }
    class Pelanggan {
        -String id
        -String nama
        -String kontak
    }
    class KatalogPaket {
        -PaketPerjalanan[] paket
        +getSemuaPaket() PaketPerjalanan[]
        +cariPaket(String) PaketPerjalanan
    }
    class PilihanPaket {
        -String kodePaket
        -int jumlah
    }
    class ItemReservasi {
        -PaketPerjalanan paket
        -int jumlah
        +getSubtotal() BigDecimal
    }
    class Reservasi {
        -String kode
        -Pelanggan pelanggan
        -ItemReservasi[] item
        -StatusReservasi status
        -HasilPembayaran pembayaran
        +getTotal() BigDecimal
        +tandaiLunas(HasilPembayaran) void
        +batalkan() void
        +cetakBukti() String
    }
    class StatusReservasi {
        <<enumeration>>
        MENUNGGU_PEMBAYARAN
        LUNAS
        DIBATALKAN
    }
    class MetodePembayaran {
        <<interface>>
        +prosesPembayaran(String, BigDecimal) HasilPembayaran
        +getNamaMetode() String
    }
    class TransferBank
    class EWallet
    class QRIS
    class HasilPembayaran {
        -String kodeTransaksi
        -String metode
        -BigDecimal jumlah
        -String keterangan
    }
    class Notifikasi {
        <<interface>>
        +kirim(Pelanggan, String) void
    }
    class NotifikasiConsole
    class LayananPemesanan {
        -KatalogPaket katalog
        -Notifikasi notifikasi
        -Reservasi[] reservasi
        +buatReservasi(Pelanggan, PilihanPaket[]) Reservasi
        +bayar(String, MetodePembayaran) HasilPembayaran
        +batalkan(String) void
    }
    class Main
    class TestPemesanan

    PaketPerjalanan <|-- PaketWisata
    PaketPerjalanan <|-- PaketTransportasi
    MetodePembayaran <|.. TransferBank
    MetodePembayaran <|.. EWallet
    MetodePembayaran <|.. QRIS
    Notifikasi <|.. NotifikasiConsole
    KatalogPaket o-- "0..*" PaketPerjalanan : agregasi
    LayananPemesanan ..> PilihanPaket : menerima pilihan
    Reservasi *-- "1..*" ItemReservasi : komposisi
    ItemReservasi --> "1" PaketPerjalanan : asosiasi
    Reservasi --> "1" Pelanggan : asosiasi
    Reservasi --> "0..1" HasilPembayaran
    Reservasi --> StatusReservasi
    LayananPemesanan --> KatalogPaket : dependency
    LayananPemesanan --> Notifikasi : dependency
    LayananPemesanan --> MetodePembayaran : dependency
    LayananPemesanan o-- "0..*" Reservasi : agregasi
    Main ..> LayananPemesanan
    TestPemesanan ..> LayananPemesanan
```

## Menjalankan

Gunakan JDK 17 atau lebih baru. Dari folder `UAS/`:

```bash
mkdir -p out
javac -d out *.java
java -cp out Main
java -cp out TestPemesanan
```

`Main` mendemonstrasikan katalog, pembuatan reservasi, pembayaran QRIS, pencetakan bukti, dan pembatalan reservasi lain. `TestPemesanan` menjalankan pemeriksaan otomatis tanpa dependency tambahan.

## Ringkasan pengujian

Test memeriksa katalog dan pencarian paket, perhitungan harga kedua jenis paket, total multi-item, seluruh tiga metode pembayaran, status dan bukti transaksi, pembatalan, serta penolakan jumlah nol, kode tidak dikenal, pilihan paket ganda, dan perubahan status yang tidak valid. Test juga memastikan strategi pembayaran tidak dipanggil untuk reservasi batal. Output sukses: `Lulus: 23 pemeriksaan.`

## Checklist persyaratan UAS

| No. | Persyaratan | Bukti pada proyek |
|---:|---|---|
| 1 | Domain aplikasi | Sistem reservasi paket perjalanan (wisata dan transportasi), dijelaskan pada bagian Deskripsi. |
| 2 | Minimal 10 class | Ada 19 file Java dengan satu tipe utama per file: 16 class, 2 interface, dan 1 enum. |
| 3 | Minimal 3 alur bisnis | Katalog, pembuatan reservasi, pembayaran, dan pembatalan dijelaskan di bagian Alur bisnis serta didemonstrasikan oleh `Main.java`. |
| 4 | Encapsulation | Atribut data memakai `private`; konstruktor memvalidasi data. Array yang diterima/disediakan disalin agar isi internal tidak dapat diubah dari luar. |
| 5 | Inheritance | `PaketWisata` dan `PaketTransportasi` mewarisi `PaketPerjalanan`. |
| 6 | Abstract class | `PaketPerjalanan` mendefinisikan perilaku abstrak `getHargaPerUnit()` dan `getDetail()`. |
| 7 | Minimal 2 interface | `MetodePembayaran` dan `Notifikasi`, dengan implementasi konkret di class masing-masing. |
| 8 | Polymorphism / dynamic dispatch | `TestPemesanan.java` memanggil `hitungHarga()` pada hasil `cariPaket()` yang bertipe referensi `PaketPerjalanan`; implementasi subclass menentukan harga saat runtime. Pemanggilan `prosesPembayaran()` melalui `MetodePembayaran` juga diuji untuk ketiga metode. |
| 9 | Relationship | Hubungan inheritance, dependency, association, aggregation, dan composition ditunjukkan pada [`diagram.md`](diagram.md). |
| 10 | Array / collection | `PaketPerjalanan[]`, `ItemReservasi[]`, `PilihanPaket[]`, `MetodePembayaran[]`, dan `Reservasi[]` menyimpan kelompok objek; tidak menggunakan `List` atau `Map`. |
| 11 | Design pattern | Strategy diterapkan lewat interface `MetodePembayaran`; implementasi pembayaran dapat dipilih saat pemanggilan `bayar()`. |
| 12 | UML class diagram | Diagram class tersedia di [`diagram.md`](diagram.md) dan disertakan di bagian desain dokumen ini. |
| 13 | Implementasi Java dapat dijalankan | Perintah compile dan run tersedia di bagian Menjalankan; telah diuji dengan `javac -Xlint:all`, `Main`, dan `TestPemesanan`. |
| 14 | Dokumentasi | README ini memuat deskripsi, alur bisnis, desain OOP, diagram, cara menjalankan, pengujian, dan checklist; test ada di `TestPemesanan.java`. |
