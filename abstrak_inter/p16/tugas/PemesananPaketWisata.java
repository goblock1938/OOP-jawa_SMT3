import java.math.BigDecimal;

public class PemesananPaketWisata extends Pemesanan {
    private final String destinasi;
    private final int jumlahPeserta;
    private final BigDecimal hargaPerOrang;

    public PemesananPaketWisata(
            String kode, String namaPelanggan, String destinasi,
            int jumlahPeserta, BigDecimal hargaPerOrang) {
        super(kode, namaPelanggan);
        this.destinasi = destinasi;
        this.jumlahPeserta = jumlahPeserta;
        this.hargaPerOrang = hargaPerOrang;
    }

    @Override
    protected void validasiKhusus() {
        if (destinasi == null || destinasi.isBlank()) {
            throw new IllegalArgumentException("Destinasi wisata wajib diisi");
        }
        if (jumlahPeserta <= 0) {
            throw new IllegalArgumentException("Jumlah peserta harus lebih dari nol");
        }
        if (hargaPerOrang == null || hargaPerOrang.signum() <= 0) {
            throw new IllegalArgumentException("Harga per orang harus lebih dari nol");
        }
    }

    @Override
    protected BigDecimal hitungBiaya() {
        return hargaPerOrang.multiply(BigDecimal.valueOf(jumlahPeserta));
    }

    @Override
    protected String prosesLayanan() {
        return "Paket wisata ke " + destinasi + " untuk " + jumlahPeserta + " peserta.";
    }

    @Override
    public String getJenisLayanan() {
        return "Paket Wisata";
    }
}
