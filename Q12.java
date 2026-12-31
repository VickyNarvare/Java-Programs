import java.util.Scanner;

public class Q12 {
  public static void main(String[] args) {
    Scanner inputScanner = new Scanner(System.in);
    System.out.println("Enter first Number: ");
    int x = inputScanner.nextInt();
    System.out.println("Enter second Number: ");
    int y = inputScanner.nextInt();
    System.out.println("Enter operator : ");
    int z = inputScanner.nextInt();
    if (x>=y && x>=z) {
      System.out.println("First number is the largest number ");
    } else if (y>=z && y>= x) {
      System.out.println("The largest number is: " + y);
    } else {
      System.out.println("The largest number is: " + z);
    }
 inputScanner.close();
  }
}
