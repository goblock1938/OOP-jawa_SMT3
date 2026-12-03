public class Gun extends Weapon {
  public int bullets;

  public Gun(int bullets) {
    this.bullets = bullets;
  }

  @Override
  public void attack() {
    info();
    if (bullets > 0) {
      bullets--;
      System.out.println("Menembakkan peluru");
      System.out.println("Sisa peluru:" + bullets);
    }
  }
}
