import java.math.BigDecimal;

public class HasilPembayaran {
    private final String kodeTransaksi;
    private final String metode;
    private final BigDecimal jumlah;
    private final String keterangan;

    public HasilPembayaran(String kodeTransaksi, String metode, BigDecimal jumlah, String keterangan) {
        if (kodeTransaksi == null || kodeTransaksi.isBlank()
                || metode == null || metode.isBlank()
                || jumlah == null || jumlah.signum() <= 0
                || keterangan == null || keterangan.isBlank()) {
            throw new IllegalArgumentException("Data pembayaran tidak valid");
        }
        this.kodeTransaksi = kodeTransaksi;
        this.metode = metode;
        this.jumlah = jumlah;
        this.keterangan = keterangan;
    }

    public BigDecimal getJumlah() {
        return jumlah;
    }

    @Override
    public String toString() {
        return "Transaksi: " + kodeTransaksi + " | Metode: " + metode
                + " | " + keterangan;
    }
}
