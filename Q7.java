import java.util.Scanner;

public class Q7 {
  public static void main(String[] args) {
    Scanner inputScanner = new Scanner(System.in);
    System.out.print("Enter first Number: ");
    int a = inputScanner.nextInt();
    System.out.print("Enter second Number: ");
    int b = inputScanner.nextInt();
    System.out.print("Enter third Number: ");
    int c = inputScanner.nextInt();
    int avg = (a + b + c) / 3;
    System.out.print("The average of three numbers is : " + avg);
    inputScanner.close();
  }
}
