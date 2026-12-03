import java.util.Arrays;
import java.util.Objects;

public class LayananPemesanan {
  private final KatalogPaket katalog;
  private final Notifikasi notifikasi;
  private Reservasi[] reservasi = new Reservasi[0];
  private int nomorBerikutnya = 1;

  public LayananPemesanan(KatalogPaket katalog, Notifikasi notifikasi) {
    this.katalog = Objects.requireNonNull(katalog, "Katalog wajib tersedia");
    this.notifikasi = Objects.requireNonNull(notifikasi, "Layanan notifikasi wajib tersedia");
  }

  public PaketPerjalanan[] lihatKatalog() {
    return katalog.getSemuaPaket();
  }

  public Reservasi buatReservasi(Pelanggan pelanggan, PilihanPaket[] pilihan) {
    Objects.requireNonNull(pelanggan, "Pelanggan wajib diisi");
    if (pilihan == null || pilihan.length == 0) {
      throw new IllegalArgumentException("Pilih minimal satu paket");
    }
    ItemReservasi[] item = new ItemReservasi[pilihan.length];
    for (int i = 0; i < pilihan.length; i++) {
      PilihanPaket pilihanPaket = pilihan[i];
      if (pilihanPaket == null) {
        throw new IllegalArgumentException("Pilihan paket tidak boleh null");
      }
      if (sudahDipilihSebelumnya(pilihan, i, pilihanPaket.getKodePaket())) {
        throw new IllegalArgumentException("Kode paket tidak boleh dipilih lebih dari sekali");
      }
      item[i] = new ItemReservasi(
          katalog.cariPaket(pilihanPaket.getKodePaket()), pilihanPaket.getJumlah());
    }
    String kode = String.format("RSV-%03d", nomorBerikutnya++);
    Reservasi baru = new Reservasi(kode, pelanggan, item);
    reservasi = Arrays.copyOf(reservasi, reservasi.length + 1);
    reservasi[reservasi.length - 1] = baru;
    notifikasi.kirim(pelanggan, "Reservasi " + kode + " dibuat; total Rp "
        + baru.getTotal().toPlainString());
    return baru;
  }

  public HasilPembayaran bayar(String kodeReservasi, MetodePembayaran metode) {
    Reservasi target = cariReservasi(kodeReservasi);
    Objects.requireNonNull(metode, "Metode pembayaran wajib dipilih");
    if (target.getStatus() != StatusReservasi.MENUNGGU_PEMBAYARAN) {
      throw new IllegalStateException("Reservasi " + kodeReservasi
          + " berstatus " + target.getStatus());
    }
    HasilPembayaran hasil = metode.prosesPembayaran(kodeReservasi, target.getTotal());
    target.tandaiLunas(hasil);
    notifikasi.kirim(target.getPelanggan(),
        "Reservasi " + kodeReservasi + " telah dibayar via " + metode.getNamaMetode());
    return hasil;
  }

  public void batalkan(String kodeReservasi) {
    Reservasi target = cariReservasi(kodeReservasi);
    target.batalkan();
    notifikasi.kirim(target.getPelanggan(), "Reservasi " + kodeReservasi + " dibatalkan");
  }

  public Reservasi cariReservasi(String kodeReservasi) {
    for (Reservasi item : reservasi) {
      if (item.getKode().equals(kodeReservasi)) {
        return item;
      }
    }
    throw new IllegalArgumentException("Reservasi tidak ditemukan: " + kodeReservasi);
  }

  public Reservasi[] getSemuaReservasi() {
    return reservasi.clone();
  }

  private boolean sudahDipilihSebelumnya(PilihanPaket[] pilihan, int batas, String kodePaket) {
    for (int i = 0; i < batas; i++) {
      if (pilihan[i] != null && pilihan[i].getKodePaket().equals(kodePaket)) {
        return true;
      }
    }
    return false;
  }
}
