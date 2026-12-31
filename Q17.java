import java.util.Scanner;

public class Q17 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.err.print("Enter Number : ");
    int num = input.nextInt();
    if (num % 2 == 0 )
      System.out.println(" The Number is Even");
    else
      System.out.println(" The Number is Odd");
    input.close();
  }
}
