import java.util.Scanner;

public class Q11 {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter a number: ");
    int number = scanner.nextInt();
    if (0 < number) {
      System.out.println("The number is positive ");
    } else if (0 == number) {
      System.out.println("The number is zero.");
    } else {
      System.out.println("The number is Negative.");
    }
    scanner.close();
  }
}
