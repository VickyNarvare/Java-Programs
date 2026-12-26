import java.util.Scanner;

public class Q4 {
  public static void main(String[] args) {
    Scanner inputScanner = new Scanner(System.in);
    System.out.println("Enter first Number: ");
    int x = inputScanner.nextInt();
    System.out.println("Enter second Number: ");
    int y = inputScanner.nextInt();
    System.out.println("The product of x and y is : " + (x * y));
    inputScanner.close();
  }
}
