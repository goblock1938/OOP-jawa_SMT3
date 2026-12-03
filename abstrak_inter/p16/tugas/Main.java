import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Pemesanan wisata = new PemesananPaketWisata(
                "W001", "Ayu", "Bromo", 2, new BigDecimal("750000"));
        Pemesanan transportasi = new PemesananTransportasi(
                "T001", "Bima", "Surabaya", "Malang",
                new BigDecimal("90"), new BigDecimal("5000"));

        System.out.println(wisata.prosesPemesanan(new TransferBank()));
        System.out.println();
        System.out.println(transportasi.prosesPemesanan(new QRIS()));
    }
}
