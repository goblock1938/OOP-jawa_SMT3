import java.math.BigDecimal;

public class ItemReservasi {
    private final PaketPerjalanan paket;
    private final int jumlah;

    public ItemReservasi(PaketPerjalanan paket, int jumlah) {
        if (paket == null || jumlah <= 0) {
            throw new IllegalArgumentException("Paket wajib dipilih dan jumlah harus positif");
        }
        this.paket = paket;
        this.jumlah = jumlah;
    }

    public PaketPerjalanan getPaket() {
        return paket;
    }

    public int getJumlah() {
        return jumlah;
    }

    public BigDecimal getSubtotal() {
        return paket.hitungHarga(jumlah);
    }
}
