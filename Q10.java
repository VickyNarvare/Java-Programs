public class Q10 {
  public static void main(String[] args) {
    String version = System.getProperty("java.version");
    if (version == null) {
      System.out.println("java is not installed ");
    } else {
      System.out.println("java is installed there Version is  : " + version);
    }
  }
}
