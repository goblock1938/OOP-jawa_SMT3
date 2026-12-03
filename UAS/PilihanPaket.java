public class PilihanPaket {
  private final String kodePaket;
  private final int jumlah;

  public PilihanPaket(String kodePaket, int jumlah) {
    if (kodePaket == null || kodePaket.isBlank() || jumlah <= 0) {
      throw new IllegalArgumentException("Kode paket wajib diisi dan jumlah harus positif");
    }
    this.kodePaket = kodePaket;
    this.jumlah = jumlah;
  }

  public String getKodePaket() {
    return kodePaket;
  }

  public int getJumlah() {
    return jumlah;
  }
}
