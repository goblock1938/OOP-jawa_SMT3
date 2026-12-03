import java.math.BigDecimal;

public class PaketTransportasi extends PaketPerjalanan {
    private final String asal;
    private final String tujuan;
    private final BigDecimal jarakKm;
    private final BigDecimal tarifPerKm;

    public PaketTransportasi(
            String kode, String nama, String asal, String tujuan,
            BigDecimal jarakKm, BigDecimal tarifPerKm) {
        super(kode, nama);
        if (asal == null || asal.isBlank() || tujuan == null || tujuan.isBlank()
                || jarakKm == null || jarakKm.signum() <= 0
                || tarifPerKm == null || tarifPerKm.signum() <= 0) {
            throw new IllegalArgumentException("Detail paket transportasi tidak valid");
        }
        this.asal = asal;
        this.tujuan = tujuan;
        this.jarakKm = jarakKm;
        this.tarifPerKm = tarifPerKm;
    }

    @Override
    protected BigDecimal getHargaPerUnit() {
        return jarakKm.multiply(tarifPerKm);
    }

    @Override
    public String getDetail() {
        return "Transportasi " + asal + " ke " + tujuan + ", " + jarakKm.toPlainString() + " km";
    }
}
