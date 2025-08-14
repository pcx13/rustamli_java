import java.util.Scanner;

public class task1_3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of your array:");

        int size = sc.nextInt();
        int[] nums = new int[size];

        System.out.println("Enter numbers:");

        for (int i = 0; i < size; i++) {
            nums[i] = sc.nextInt();
        }

        System.out.println("Array elements that are multiples of 3:");
        for (int num : nums) {
            if (num % 3 == 0) {
                System.out.println(num);
            }
        }

        sc.close();
    }
}
