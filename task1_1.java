import java.util.InputMismatchException;
import java.util.Scanner;

public class task1_1 {
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number:");

    try {
      int num = sc.nextInt();

      if (num > 7) {
        System.out.println("Hello");
      } else {
        System.out.println("Goodbye");
      }
    } catch (InputMismatchException e) {
      System.out.println("Wrong format");
    }

    sc.close();
  }
}