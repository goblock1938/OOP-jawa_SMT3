public class SmartPhone extends Phone implements Camera, CardReader {
  public String lens;

  public SmartPhone(String phoneNumber, String lens) {
    super(phoneNumber);
    this.lens = lens;
  }

  @Override
  public void captureImage() {
    System.out.println("Mengambil gambar menggunakan lensa " + lens + ".");
  }

  @Override
  public void readCard() {
    System.out.println("Membaca kartu pada SmartPhone " + phoneNumber + ".");
  }
}
