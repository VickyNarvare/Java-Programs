import java.util.Scanner;

class Q13 {
  public static void main(String args[]) {
    Scanner input = new Scanner(System.in);
    System.err.print("Enter Month : ");
    int month = input.nextInt();
    switch (month) {
      case 1:
      case 3:
      case 5:
      case 7:
      case 8:
      case 10:
      case 12:
        System.err.println("The day in a month is 31");
        break;
      case 4:
      case 6:
      case 9:
      case 11:
        System.out.println("the day in a month is 30");
        break;
      case 2:
        System.out.println("The day in a month is 28");
        break;
      default:
        System.out.println("Invalid Month");
        break;
    }

    input.close();
  }
}
