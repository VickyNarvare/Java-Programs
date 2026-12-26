import java.util.Scanner;

public class Q5 {
  public static void main(String[] args) {
    Scanner inputScanner = new Scanner(System.in);
    System.out.println("Enter first Number: ");
    int x = inputScanner.nextInt();
    System.out.println("Enter second Number: ");
    int y = inputScanner.nextInt();
    System.out.println("Enter operator : ");
    char operator = inputScanner.next().charAt(0);
    switch (operator) {
      case '+':
        System.out.println("the Sum of x and y is : " + (x + y));
        break;
      case '-':
        System.out.println("the Difference of x and y is : " + (x - y));
        break;
      case '/':
        System.out.println("the Quotient of x and y is : " + (x / y));
        break;
      case '*':
        System.out.println("the Product of x and y is : " + (x * y));
        break;
      case '%':
        System.out.println("the Remainder of x and y is : " + (x % y));
        	break;
      		default:
        		System.err.println("Invalid operator");
       		 break;
    }
    inputScanner.close();
  }
}
