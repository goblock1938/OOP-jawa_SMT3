import java.math.BigDecimal;

public class TransferBank implements MetodePembayaran {
    @Override
    public HasilPembayaran prosesPembayaran(String kodeReservasi, BigDecimal jumlah) {
        return new HasilPembayaran(kodeReservasi, getNamaMetode(), jumlah,
                "Transfer simulasi berhasil; gunakan kode berita transfer " + kodeReservasi);
    }

    @Override
    public String getNamaMetode() {
        return "Transfer Bank";
    }
}
