import java.math.BigDecimal;
import java.util.Objects;

public abstract class Pemesanan {
    private final String kode;
    private final String namaPelanggan;

    protected Pemesanan(String kode, String namaPelanggan) {
        this.kode = kode;
        this.namaPelanggan = namaPelanggan;
    }

    public final BuktiTransaksi prosesPemesanan(Pembayaran pembayaran) {
        Objects.requireNonNull(pembayaran, "Metode pembayaran wajib dipilih");
        validasiPemesanan();

        BigDecimal total = hitungBiaya();
        String detailLayanan = prosesLayanan();
        String detailPembayaran = pembayaran.prosesPembayaran(total);
        return new BuktiTransaksi(
                kode, namaPelanggan, getJenisLayanan(), total,
                detailLayanan, pembayaran.getNamaMetode(), detailPembayaran);
    }

    private void validasiPemesanan() {
        if (kode == null || kode.isBlank()) {
            throw new IllegalArgumentException("Kode pemesanan wajib diisi");
        }
        if (namaPelanggan == null || namaPelanggan.isBlank()) {
            throw new IllegalArgumentException("Nama pelanggan wajib diisi");
        }
        validasiKhusus();
    }

    protected abstract void validasiKhusus();

    protected abstract BigDecimal hitungBiaya();

    protected abstract String prosesLayanan();

    public abstract String getJenisLayanan();
}
