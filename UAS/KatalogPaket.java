public class KatalogPaket {
    private final PaketPerjalanan[] paket;

    public KatalogPaket(PaketPerjalanan[] daftarPaket) {
        if (daftarPaket == null || daftarPaket.length == 0) {
            throw new IllegalArgumentException("Katalog harus berisi paket");
        }
        paket = daftarPaket.clone();
        for (int i = 0; i < paket.length; i++) {
            PaketPerjalanan item = paket[i];
            if (item == null || cariSebelumnya(i, item.getKode())) {
                throw new IllegalArgumentException("Paket null atau kode paket duplikat");
            }
        }
    }

    public PaketPerjalanan[] getSemuaPaket() {
        return paket.clone();
    }

    public PaketPerjalanan cariPaket(String kode) {
        for (PaketPerjalanan item : paket) {
            if (item.getKode().equals(kode)) {
                return item;
            }
        }
        throw new IllegalArgumentException("Paket tidak ditemukan: " + kode);
    }

    private boolean cariSebelumnya(int batas, String kode) {
        for (int i = 0; i < batas; i++) {
            if (paket[i].getKode().equals(kode)) {
                return true;
            }
        }
        return false;
    }
}
