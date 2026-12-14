
//Check if a Number is Armstrong
import java.util.Scanner;

public class Problem11 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int original = num;
        int temp = num;
        int count = 0;
        int sum = 0;

        // Count number of digits
        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        temp = num;

        // Calculate Armstrong sum
        while (temp > 0) {

            int digit = temp % 10;

            sum = sum + (int) Math.pow(digit, count);

            temp = temp / 10;
        }

        // Check Armstrong number
        if (sum == original && original >= 0) {
            System.out.println(original + " is an Armstrong Number");
        } else {
            System.out.println(original + " is not an Armstrong Number");
        }

        sc.close();
    }

}
