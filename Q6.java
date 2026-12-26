import java.util.Scanner;

public class Q6 {
  public static void main(String[] args) {
    Scanner inputScanner = new Scanner(System.in);
    System.out.print("Enter radius Number: ");
    int r = inputScanner.nextInt();
    double PI = 3.14;
    double area = PI * r * r;
    System.out.print("The area of circle is : " + area);
    double Perimeter = 2 * PI * r;
    System.out.print("The perimeter of circle is : " + Perimeter);

    inputScanner.close();
  }
}
