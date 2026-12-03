import java.math.BigDecimal;

public class QRIS implements Pembayaran {
    @Override
    public String getNamaMetode() {
        return "QRIS";
    }

    @Override
    public String prosesPembayaran(BigDecimal jumlah) {
        validasiJumlah(jumlah);
        return "Simulasi pembayaran QRIS sebesar Rp " + jumlah.toPlainString() + " berhasil.";
    }
}
