import java.math.BigDecimal;

public class Main {
  public static void main(String[] args) {
    KatalogPaket katalog = new KatalogPaket(new PaketPerjalanan[] {
        new PaketWisata("WIS-001", "Bromo Sunrise", "Gunung Bromo", 2,
            new BigDecimal("750000")),
        new PaketWisata("WIS-002", "Bali Escape", "Bali", 4,
            new BigDecimal("1800000")),
        new PaketTransportasi("TRP-001", "Surabaya-Malang", "Surabaya", "Malang",
            new BigDecimal("90"), new BigDecimal("5000")) });
    LayananPemesanan layanan = new LayananPemesanan(katalog, new NotifikasiConsole());
    Pelanggan pelanggan = new Pelanggan("PLG-001", "Ayu", "ayu@example.com");

    System.out.println("=== KATALOG PAKET ===");
    for (PaketPerjalanan paket : layanan.lihatKatalog()) {
      System.out.println(paket);
    }

    PilihanPaket[] pilihan = {
        new PilihanPaket("WIS-001", 2),
        new PilihanPaket("TRP-001", 1) };
    Reservasi reservasi = layanan.buatReservasi(pelanggan, pilihan);

    layanan.bayar(reservasi.getKode(), new QRIS());
    System.out.println(reservasi.cetakBukti());

    Reservasi dibatalkan = layanan.buatReservasi(
        pelanggan, new PilihanPaket[] { new PilihanPaket("WIS-002", 1) });
    layanan.batalkan(dibatalkan.getKode());
    System.out.println("\n=== RIWAYAT RESERVASI ===");
    for (Reservasi item : layanan.getSemuaReservasi()) {
      System.out.println(item.getKode() + " | " + item.getStatus());
    }
  }
}
