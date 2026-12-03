public class Main {
  public static void main(String[] args) {
    UsbFlash usbFlash = new UsbFlash("USB Flashdisk", 32);
    Gun gun = new Gun("Gun");
    Ballpoint ballpoint = new Ballpoint("Ballpoint Multifungsi", 16);

    System.out.println("=== USB FLASH ===");
    usbFlash.storageMedia();

    System.out.println("\n=== GUN ===");
    gun.laserPointer();

    System.out.println("\n=== BALLPOINT ===");
    ballpoint.draw();
    ballpoint.laserPointer();
    ballpoint.storageMedia();
  }
}
