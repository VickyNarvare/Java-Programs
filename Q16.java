import java.util.Scanner;

public class Q16 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.err.print("Enter Number : ");
    int num = input.nextInt();
    if (num % 5 == 0 && num % 11 == 0)
      System.out.println(" The Number is divisible by 5 and 11");
    else
      System.out.println(" The Number is Not divisible by 5 and 11");
    input.close();
  }
}
