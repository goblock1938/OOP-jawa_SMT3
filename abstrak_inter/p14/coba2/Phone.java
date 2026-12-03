public class Phone {
  public String phoneNumber;

  public Phone(String phoneNumber) {
    this.phoneNumber = phoneNumber;
  }

  public void call() {
    System.out.println("Memanggil dari nomor " + phoneNumber + "...");
  }

  public void receiveCall() {
    System.out.println("Menerima panggilan masuk ke " + phoneNumber + "...");
  }
}
