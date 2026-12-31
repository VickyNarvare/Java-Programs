import java.util.Scanner;

class Q14 {
  public static void main(String args[]) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter Char (a to z and A to Z) : ");
    char charIn = input.next().charAt(0);
    if (!((charIn >= 'a' && charIn <= 'z') || (charIn >= 'A' && charIn <= 'Z'))) {
      System.out.println("Please enter an alphabet character (a to z or A to Z).");
    } else if (charIn == 'a' || charIn == 'e' || charIn == 'i' || charIn == 'o' || charIn == 'u' || charIn == 'A'
        || charIn == 'E' || charIn == 'I' || charIn == 'O' || charIn == 'U') {
      System.out.println("Vowel");
    } else {
      System.out.println("Consonant");
    }
    input.close();
  }
}
