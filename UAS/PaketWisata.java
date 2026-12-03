import java.math.BigDecimal;

public class PaketWisata extends PaketPerjalanan {
    private final String destinasi;
    private final int durasiHari;
    private final BigDecimal hargaPerOrang;

    public PaketWisata(
            String kode, String nama, String destinasi, int durasiHari, BigDecimal hargaPerOrang) {
        super(kode, nama);
        if (destinasi == null || destinasi.isBlank() || durasiHari <= 0
                || hargaPerOrang == null || hargaPerOrang.signum() <= 0) {
            throw new IllegalArgumentException("Detail paket wisata tidak valid");
        }
        this.destinasi = destinasi;
        this.durasiHari = durasiHari;
        this.hargaPerOrang = hargaPerOrang;
    }

    @Override
    protected BigDecimal getHargaPerUnit() {
        return hargaPerOrang;
    }

    @Override
    public String getDetail() {
        return "Wisata " + destinasi + ", " + durasiHari + " hari";
    }
}
