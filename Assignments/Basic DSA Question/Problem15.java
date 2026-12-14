
import java.util.Scanner;

//Count the Number of Digits in a Number

public class Problem15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int num = sc.nextInt();

        int count = 0;

        while (num > 0) {
            count++;
            num = num / 10;
        }

        System.out.println("Total Digit : " + count);
    }
}
