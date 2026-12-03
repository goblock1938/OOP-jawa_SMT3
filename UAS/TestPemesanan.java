import java.math.BigDecimal;

public class TestPemesanan {
    private static int jumlahTes;

    public static void main(String[] args) {
        KatalogPaket katalog = new KatalogPaket(new PaketPerjalanan[] {
                new PaketWisata("WIS-001", "Bromo Sunrise", "Gunung Bromo", 2,
                        new BigDecimal("750000")),
                new PaketTransportasi("TRP-001", "Surabaya-Malang", "Surabaya", "Malang",
                        new BigDecimal("90"), new BigDecimal("5000"))});
        LayananPemesanan layanan = new LayananPemesanan(katalog, (pelanggan, pesan) -> {});
        Pelanggan pelanggan = new Pelanggan("PLG-001", "Ayu", "ayu@example.com");
        PilihanPaket[] pilihan = {
                new PilihanPaket("WIS-001", 2),
                new PilihanPaket("TRP-001", 1)};

        periksa(layanan.lihatKatalog().length == 2, "Katalog mengembalikan seluruh paket");
        periksa(katalog.cariPaket("WIS-001") instanceof PaketWisata,
                "Dynamic dispatch memilih implementasi paket wisata");
        periksa(katalog.cariPaket("TRP-001").hitungHarga(1).compareTo(new BigDecimal("450000")) == 0,
                "Dynamic dispatch menghitung transportasi berdasarkan jarak dan tarif");

        MetodePembayaran[] metode = {
                new TransferBank(), new EWallet(), new QRIS()};
        for (MetodePembayaran pilihanPembayaran : metode) {
            Reservasi reservasi = layanan.buatReservasi(pelanggan, pilihan);
            periksa(reservasi.getTotal().compareTo(new BigDecimal("1950000")) == 0,
                    "Total reservasi harus menjumlahkan seluruh item");
            HasilPembayaran hasil = layanan.bayar(reservasi.getKode(), pilihanPembayaran);
            periksa(reservasi.getStatus() == StatusReservasi.LUNAS,
                    "Pembayaran mengubah status menjadi lunas");
            periksa(hasil.getJumlah().compareTo(reservasi.getTotal()) == 0,
                    "Nominal pembayaran harus sama dengan total");
            periksa(reservasi.cetakBukti().contains(pilihanPembayaran.getNamaMetode()),
                    "Bukti menampilkan metode pembayaran");
        }

        Reservasi pending = layanan.buatReservasi(
                pelanggan, new PilihanPaket[] {new PilihanPaket("WIS-001", 1)});
        layanan.batalkan(pending.getKode());
        periksa(pending.getStatus() == StatusReservasi.DIBATALKAN,
                "Reservasi menunggu dapat dibatalkan");
        boolean[] pembayaranDipanggil = {false};
        MetodePembayaran pembayaranTerlarang = new MetodePembayaran() {
            @Override
            public HasilPembayaran prosesPembayaran(String kode, BigDecimal jumlah) {
                pembayaranDipanggil[0] = true;
                return new HasilPembayaran(kode, getNamaMetode(), jumlah, "Tidak semestinya dipanggil");
            }

            @Override
            public String getNamaMetode() {
                return "Test";
            }
        };
        harapkanGagal(() -> layanan.bayar(pending.getKode(), pembayaranTerlarang),
                IllegalStateException.class);
        periksa(!pembayaranDipanggil[0], "Pembayaran tidak boleh diproses untuk reservasi batal");
        Reservasi lunas = layanan.cariReservasi("RSV-001");
        harapkanGagal(lunas::batalkan, IllegalStateException.class);
        harapkanGagal(() -> new PilihanPaket("WIS-001", 0), IllegalArgumentException.class);
        harapkanGagal(() -> layanan.buatReservasi(pelanggan,
                        new PilihanPaket[] {
                                new PilihanPaket("WIS-001", 1), new PilihanPaket("WIS-001", 2)}),
                IllegalArgumentException.class);
        harapkanGagal(() -> layanan.buatReservasi(pelanggan,
                        new PilihanPaket[] {new PilihanPaket("KODE-SALAH", 1)}),
                IllegalArgumentException.class);
        harapkanGagal(() -> katalog.cariPaket("KODE-SALAH"), IllegalArgumentException.class);

        System.out.println("Lulus: " + jumlahTes + " pemeriksaan.");
    }

    private static void periksa(boolean kondisi, String pesan) {
        if (!kondisi) {
            throw new AssertionError(pesan);
        }
        jumlahTes++;
    }

    private static void harapkanGagal(Runnable aksi, Class<? extends RuntimeException> tipe) {
        try {
            aksi.run();
        } catch (RuntimeException error) {
            if (tipe.isInstance(error)) {
                jumlahTes++;
                return;
            }
            throw new AssertionError("Tipe exception tidak sesuai: " + error, error);
        }
        throw new AssertionError("Seharusnya terjadi " + tipe.getSimpleName());
    }
}
