import java.math.BigDecimal;

public abstract class PaketPerjalanan {
    private final String kode;
    private final String nama;

    protected PaketPerjalanan(String kode, String nama) {
        if (kode == null || kode.isBlank() || nama == null || nama.isBlank()) {
            throw new IllegalArgumentException("Kode dan nama paket wajib diisi");
        }
        this.kode = kode;
        this.nama = nama;
    }

    public final String getKode() {
        return kode;
    }

    public final String getNama() {
        return nama;
    }

    public final BigDecimal hitungHarga(int jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah harus lebih dari nol");
        }
        return getHargaPerUnit().multiply(BigDecimal.valueOf(jumlah));
    }

    protected abstract BigDecimal getHargaPerUnit();

    public abstract String getDetail();

    @Override
    public final String toString() {
        return kode + " - " + nama + " | " + getDetail()
                + " | Harga/unit: Rp " + getHargaPerUnit().toPlainString();
    }
}
