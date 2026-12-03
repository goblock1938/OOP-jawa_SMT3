import java.math.BigDecimal;

public interface Pembayaran {
    String getNamaMetode();

    String prosesPembayaran(BigDecimal jumlah);

    default void validasiJumlah(BigDecimal jumlah) {
        if (jumlah == null || jumlah.signum() <= 0) {
            throw new IllegalArgumentException("Jumlah pembayaran harus lebih dari nol");
        }
    }
}
