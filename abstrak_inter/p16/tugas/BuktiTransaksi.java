import java.math.BigDecimal;

public class BuktiTransaksi {
    private final String kodePemesanan;
    private final String namaPelanggan;
    private final String jenisLayanan;
    private final BigDecimal totalBiaya;
    private final String detailLayanan;
    private final String metodePembayaran;
    private final String detailPembayaran;

    public BuktiTransaksi(
            String kodePemesanan, String namaPelanggan, String jenisLayanan,
            BigDecimal totalBiaya, String detailLayanan,
            String metodePembayaran, String detailPembayaran) {
        this.kodePemesanan = kodePemesanan;
        this.namaPelanggan = namaPelanggan;
        this.jenisLayanan = jenisLayanan;
        this.totalBiaya = totalBiaya;
        this.detailLayanan = detailLayanan;
        this.metodePembayaran = metodePembayaran;
        this.detailPembayaran = detailPembayaran;
    }

    public BigDecimal getTotalBiaya() {
        return totalBiaya;
    }

    public String getMetodePembayaran() {
        return metodePembayaran;
    }

    @Override
    public String toString() {
        return "=== BUKTI TRANSAKSI ===\n"
                + "Kode pemesanan: " + kodePemesanan + "\n"
                + "Pelanggan: " + namaPelanggan + "\n"
                + "Layanan: " + jenisLayanan + "\n"
                + "Detail: " + detailLayanan + "\n"
                + "Total biaya: Rp " + totalBiaya.toPlainString() + "\n"
                + "Metode pembayaran: " + metodePembayaran + "\n"
                + "Status pembayaran: " + detailPembayaran;
    }
}
