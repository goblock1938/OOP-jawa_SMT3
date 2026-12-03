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
