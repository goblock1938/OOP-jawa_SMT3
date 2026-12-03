import java.math.BigDecimal;
import java.util.List;

public class TestPemesanan {
    public static void main(String[] args) {
        List<Pembayaran> metodePembayaran =
                List.of(new TransferBank(), new EWallet(), new QRIS());
        int jumlahPengujian = 0;

        for (Pembayaran pembayaran : metodePembayaran) {
            BuktiTransaksi wisata = buatWisata().prosesPemesanan(pembayaran);
            periksa(wisata.getTotalBiaya().compareTo(new BigDecimal("1500000")) == 0,
                    "Biaya paket wisata harus dihitung dari jumlah peserta");
            periksa(wisata.getMetodePembayaran().equals(pembayaran.getNamaMetode()),
                    "Metode pembayaran wisata harus sesuai");

            BuktiTransaksi transportasi = buatTransportasi().prosesPemesanan(pembayaran);
            periksa(transportasi.getTotalBiaya().compareTo(new BigDecimal("450000")) == 0,
                    "Biaya transportasi harus dihitung dari jarak dan tarif");
            periksa(transportasi.getMetodePembayaran().equals(pembayaran.getNamaMetode()),
                    "Metode pembayaran transportasi harus sesuai");
            jumlahPengujian += 2;
        }

        harapkanGagal(() -> new PemesananPaketWisata(
                "W002", "Ayu", "Bromo", 0, new BigDecimal("750000"))
                .prosesPemesanan(new QRIS()));
        harapkanGagal(() -> new TransferBank().prosesPembayaran(BigDecimal.ZERO));

        System.out.println("Lulus: " + jumlahPengujian
                + " kombinasi layanan-pembayaran dan 2 validasi.");
    }

    private static Pemesanan buatWisata() {
        return new PemesananPaketWisata(
                "W001", "Ayu", "Bromo", 2, new BigDecimal("750000"));
    }

    private static Pemesanan buatTransportasi() {
        return new PemesananTransportasi(
                "T001", "Bima", "Surabaya", "Malang",
                new BigDecimal("90"), new BigDecimal("5000"));
    }

    private static void periksa(boolean kondisi, String pesan) {
        if (!kondisi) {
            throw new AssertionError(pesan);
        }
    }

    private static void harapkanGagal(Runnable aksi) {
        try {
            aksi.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("Seharusnya terjadi IllegalArgumentException");
    }
}
