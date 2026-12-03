import java.math.BigDecimal;

public class Reservasi {
  private final String kode;
  private final Pelanggan pelanggan;
  private final ItemReservasi[] item;
  private StatusReservasi status;
  private HasilPembayaran pembayaran;

  public Reservasi(String kode, Pelanggan pelanggan, ItemReservasi[] item) {
    if (kode == null || kode.isBlank() || pelanggan == null || item == null || item.length == 0) {
      throw new IllegalArgumentException("Data reservasi tidak lengkap");
    }
    this.kode = kode;
    this.pelanggan = pelanggan;
    this.item = item.clone();
    this.status = StatusReservasi.MENUNGGU_PEMBAYARAN;
  }

  public String getKode() {
    return kode;
  }

  public Pelanggan getPelanggan() {
    return pelanggan;
  }

  public ItemReservasi[] getItem() {
    return item.clone();
  }

  public StatusReservasi getStatus() {
    return status;
  }

  public HasilPembayaran getPembayaran() {
    return pembayaran;
  }

  public BigDecimal getTotal() {
    BigDecimal total = BigDecimal.ZERO;
    for (ItemReservasi detail : item) {
      total = total.add(detail.getSubtotal());
    }
    return total;
  }

  public void tandaiLunas(HasilPembayaran hasil) {
    pastikanMenungguPembayaran();
    if (hasil == null || hasil.getJumlah().compareTo(getTotal()) != 0) {
      throw new IllegalArgumentException("Hasil pembayaran tidak sesuai total reservasi");
    }
    pembayaran = hasil;
    status = StatusReservasi.LUNAS;
  }

  public void batalkan() {
    pastikanMenungguPembayaran();
    status = StatusReservasi.DIBATALKAN;
  }

  private void pastikanMenungguPembayaran() {
    if (status != StatusReservasi.MENUNGGU_PEMBAYARAN) {
      throw new IllegalStateException("Reservasi " + kode + " berstatus " + status);
    }
  }

  public String cetakBukti() {
    if (status != StatusReservasi.LUNAS) {
      throw new IllegalStateException("Bukti pembayaran hanya tersedia untuk reservasi lunas");
    }
    return "=== BUKTI RESERVASI ===\n"
        + "Kode: " + kode + "\n"
        + "Pelanggan: " + pelanggan.getNama() + "\n"
        + "Total: Rp " + getTotal().toPlainString() + "\n"
        + pembayaran;
  }
}
