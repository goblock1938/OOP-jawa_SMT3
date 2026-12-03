```mermaid
classDiagram
    class Pemesanan {
        <<abstract>>
        -String kode
        -String namaPelanggan
        +prosesPemesanan(Pembayaran) BuktiTransaksi
        #validasiKhusus()*
        #hitungBiaya()* BigDecimal
        #prosesLayanan()* String
        +getJenisLayanan()* String
    }
    class PemesananPaketWisata {
        -String destinasi
        -int jumlahPeserta
        -BigDecimal hargaPerOrang
        #hitungBiaya() BigDecimal
        #prosesLayanan() String
    }
    class PemesananTransportasi {
        -String titikJemput
        -String tujuan
        -BigDecimal jarakKm
        -BigDecimal tarifPerKm
        #hitungBiaya() BigDecimal
        #prosesLayanan() String
    }
    class Pembayaran {
        <<interface>>
        +getNamaMetode() String
        +prosesPembayaran(BigDecimal) String
        +validasiJumlah(BigDecimal) void
    }
    class TransferBank
    class EWallet
    class QRIS
    class BuktiTransaksi {
        -String kodePemesanan
        -String namaPelanggan
        -String jenisLayanan
        -BigDecimal totalBiaya
        -String detailLayanan
        -String metodePembayaran
        -String detailPembayaran
        +getTotalBiaya() BigDecimal
        +getMetodePembayaran() String
    }
    class Main
    class TestPemesanan

    Pemesanan <|-- PemesananPaketWisata
    Pemesanan <|-- PemesananTransportasi
    Pembayaran <|.. TransferBank
    Pembayaran <|.. EWallet
    Pembayaran <|.. QRIS
    Pemesanan ..> Pembayaran : menggunakan
    Pemesanan ..> BuktiTransaksi : menghasilkan
    Main ..> Pemesanan
    TestPemesanan ..> Pemesanan
    TestPemesanan ..> Pembayaran
```
