public class Main {
  public static void main(String[] args) {
    SmartPhone hp = new SmartPhone("081234567890", "Wide 48MP");

    hp.call();
    hp.receiveCall();
    hp.captureImage();
    hp.readCard();
  }
}
