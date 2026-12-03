import java.math.BigDecimal;

public class TransferBank implements Pembayaran {
    @Override
    public String getNamaMetode() {
        return "Transfer Bank";
    }

    @Override
    public String prosesPembayaran(BigDecimal jumlah) {
        validasiJumlah(jumlah);
        return "Simulasi transfer bank sebesar Rp " + jumlah.toPlainString() + " berhasil.";
    }
}
