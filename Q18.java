import java.util.Scanner;

public class Q18 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter Math Marks : ");
    int Math = input.nextInt();
    System.out.print("Enter Physics Marks : ");
    int Physics = input.nextInt();
    System.out.print("Enter Chemistry Marks : ");
    int Chemistry = input.nextInt();
    System.out.print("Enter Bio Marks : ");
    int Bio = input.nextInt();
    System.out.print("Enter Computer Marks : ");
    int Computer = input.nextInt();
    int result = ((Math + Chemistry + Physics + Bio + Computer) * 100) / 5;
    System.out.println("Percentage: " + result + "%");
    input.close();
  }
} 
