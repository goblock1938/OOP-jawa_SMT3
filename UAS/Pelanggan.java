public class Pelanggan {
    private final String id;
    private final String nama;
    private final String kontak;

    public Pelanggan(String id, String nama, String kontak) {
        if (id == null || id.isBlank() || nama == null || nama.isBlank()
                || kontak == null || kontak.isBlank()) {
            throw new IllegalArgumentException("ID, nama, dan kontak pelanggan wajib diisi");
        }
        this.id = id;
        this.nama = nama;
        this.kontak = kontak;
    }

    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getKontak() {
        return kontak;
    }
}
