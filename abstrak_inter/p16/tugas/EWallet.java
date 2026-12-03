import java.math.BigDecimal;

public class EWallet implements Pembayaran {
    @Override
    public String getNamaMetode() {
        return "E-Wallet";
    }

    @Override
    public String prosesPembayaran(BigDecimal jumlah) {
        validasiJumlah(jumlah);
        return "Simulasi pembayaran E-Wallet sebesar Rp " + jumlah.toPlainString() + " berhasil.";
    }
}
