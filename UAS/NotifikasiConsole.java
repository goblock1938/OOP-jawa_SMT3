public class NotifikasiConsole implements Notifikasi {
    @Override
    public void kirim(Pelanggan pelanggan, String pesan) {
        System.out.println("[Notifikasi untuk " + pelanggan.getNama() + "] " + pesan);
    }
}
