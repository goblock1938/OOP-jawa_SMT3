public class Gun implements LaserPointer {
  private String nama;

  public Gun(String nama) {
    this.nama = nama;
  }

  @Override
  public void laserPointer() {
    System.out.println(nama + " mengaktifkan fungsi laser pointer untuk membidik.");
  }
}
