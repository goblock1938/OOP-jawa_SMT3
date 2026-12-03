import java.math.BigDecimal;

public class EWallet implements MetodePembayaran {
    @Override
    public HasilPembayaran prosesPembayaran(String kodeReservasi, BigDecimal jumlah) {
        return new HasilPembayaran(kodeReservasi, getNamaMetode(), jumlah,
                "Pembayaran simulasi E-Wallet berhasil");
    }

    @Override
    public String getNamaMetode() {
        return "E-Wallet";
    }
}
