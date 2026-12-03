import java.math.BigDecimal;

public interface MetodePembayaran {
    HasilPembayaran prosesPembayaran(String kodeReservasi, BigDecimal jumlah);

    String getNamaMetode();
}
