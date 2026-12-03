import java.math.BigDecimal;

public class PemesananTransportasi extends Pemesanan {
    private final String titikJemput;
    private final String tujuan;
    private final BigDecimal jarakKm;
    private final BigDecimal tarifPerKm;

    public PemesananTransportasi(
            String kode, String namaPelanggan, String titikJemput, String tujuan,
            BigDecimal jarakKm, BigDecimal tarifPerKm) {
        super(kode, namaPelanggan);
        this.titikJemput = titikJemput;
        this.tujuan = tujuan;
        this.jarakKm = jarakKm;
        this.tarifPerKm = tarifPerKm;
    }

    @Override
    protected void validasiKhusus() {
        if (titikJemput == null || titikJemput.isBlank()
                || tujuan == null || tujuan.isBlank()) {
            throw new IllegalArgumentException("Titik jemput dan tujuan wajib diisi");
        }
        if (jarakKm == null || jarakKm.signum() <= 0) {
            throw new IllegalArgumentException("Jarak harus lebih dari nol");
        }
        if (tarifPerKm == null || tarifPerKm.signum() <= 0) {
            throw new IllegalArgumentException("Tarif per kilometer harus lebih dari nol");
        }
    }

    @Override
    protected BigDecimal hitungBiaya() {
        return jarakKm.multiply(tarifPerKm);
    }

    @Override
    protected String prosesLayanan() {
        return "Transportasi dari " + titikJemput + " ke " + tujuan
                + " sejauh " + jarakKm.stripTrailingZeros().toPlainString() + " km.";
    }

    @Override
    public String getJenisLayanan() {
        return "Paket Transportasi";
    }
}
