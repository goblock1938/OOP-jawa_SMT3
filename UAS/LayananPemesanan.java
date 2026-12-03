import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class LayananPemesanan {
    private final KatalogPaket katalog;
    private final Notifikasi notifikasi;
    private final Map<String, Reservasi> reservasi = new LinkedHashMap<>();
    private int nomorBerikutnya = 1;

    public LayananPemesanan(KatalogPaket katalog, Notifikasi notifikasi) {
        this.katalog = Objects.requireNonNull(katalog, "Katalog wajib tersedia");
        this.notifikasi = Objects.requireNonNull(notifikasi, "Layanan notifikasi wajib tersedia");
    }

    public List<PaketPerjalanan> lihatKatalog() {
        return katalog.getSemuaPaket();
    }

    public Reservasi buatReservasi(Pelanggan pelanggan, Map<String, Integer> pilihan) {
        Objects.requireNonNull(pelanggan, "Pelanggan wajib diisi");
        if (pilihan == null || pilihan.isEmpty()) {
            throw new IllegalArgumentException("Pilih minimal satu paket");
        }
        List<ItemReservasi> item = new ArrayList<>();
        for (Map.Entry<String, Integer> pilihanPaket : pilihan.entrySet()) {
            item.add(new ItemReservasi(
                    katalog.cariPaket(pilihanPaket.getKey()), pilihanPaket.getValue()));
        }
        String kode = String.format("RSV-%03d", nomorBerikutnya++);
        Reservasi baru = new Reservasi(kode, pelanggan, item);
        reservasi.put(kode, baru);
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
        Reservasi hasil = reservasi.get(kodeReservasi);
        if (hasil == null) {
            throw new IllegalArgumentException("Reservasi tidak ditemukan: " + kodeReservasi);
        }
        return hasil;
    }

    public List<Reservasi> getSemuaReservasi() {
        return List.copyOf(reservasi.values());
    }
}
