public class Ballpoint implements Drawable, LaserPointer, StorageMedia {
  private String nama;
  private int kapasitasGB;

  public Ballpoint(String nama, int kapasitasGB) {
    this.nama = nama;
    this.kapasitasGB = kapasitasGB;
  }

  @Override
  public void draw() {
    System.out.println(nama + " sedang digunakan untuk menulis/menggambar.");
  }

  @Override
  public void laserPointer() {
    System.out.println(nama + " mengaktifkan fungsi laser pointer presentasi.");
  }

  @Override
  public void storageMedia() {
    System.out.println(nama + " berfungsi sebagai media penyimpanan data (" + kapasitasGB + " GB).");
  }
}
