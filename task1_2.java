import java.util.Scanner;

public class task1_2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name:");

        try {
            String name = sc.nextLine();
            if (name.equalsIgnoreCase("John")) {
                System.out.println("Hello, John");
            } else {
                System.out.println("There is no such name");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}
