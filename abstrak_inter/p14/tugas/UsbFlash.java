public class UsbFlash implements StorageMedia {
  private String nama;
  private int kapasitasGB;

  public UsbFlash(String nama, int kapasitasGB) {
    this.nama = nama;
    this.kapasitasGB = kapasitasGB;
  }

  @Override
  public void storageMedia() {
    System.out.println(nama + " berfungsi sebagai media penyimpanan (" + kapasitasGB + " GB).");
  }
}
