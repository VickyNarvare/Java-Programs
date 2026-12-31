import java.util.Scanner;

public class Q15 {
  public static void main(String[] args) {
     Scanner input = new Scanner(System.in);
    System.err.print("Enter Year : ");
    int x = input.nextInt();
    if (x % 4 == 0 || x % 400 == 0 && x % 100 != 0)
      System.out.println("Given Year is leap Year");
    else
      System.out.println("Given Year is Not a leap Year");
    input.close();
  }
}
