import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class KatalogPaket {
    private final Map<String, PaketPerjalanan> paket;

    public KatalogPaket(List<PaketPerjalanan> daftarPaket) {
        if (daftarPaket == null || daftarPaket.isEmpty()) {
            throw new IllegalArgumentException("Katalog harus berisi paket");
        }
        Map<String, PaketPerjalanan> data = new LinkedHashMap<>();
        for (PaketPerjalanan item : daftarPaket) {
            if (item == null || data.putIfAbsent(item.getKode(), item) != null) {
                throw new IllegalArgumentException("Paket null atau kode paket duplikat");
            }
        }
        paket = Collections.unmodifiableMap(data);
    }

    public List<PaketPerjalanan> getSemuaPaket() {
        return List.copyOf(paket.values());
    }

    public PaketPerjalanan cariPaket(String kode) {
        PaketPerjalanan hasil = paket.get(kode);
        if (hasil == null) {
            throw new IllegalArgumentException("Paket tidak ditemukan: " + kode);
        }
        return hasil;
    }
}
