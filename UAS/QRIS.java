import java.math.BigDecimal;

public class QRIS implements MetodePembayaran {
    @Override
    public HasilPembayaran prosesPembayaran(String kodeReservasi, BigDecimal jumlah) {
        return new HasilPembayaran(kodeReservasi, getNamaMetode(), jumlah,
                "Pembayaran simulasi QRIS berhasil");
    }

    @Override
    public String getNamaMetode() {
        return "QRIS";
    }
}
