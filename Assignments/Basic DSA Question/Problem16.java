// Print the Prime Numbers in a Range

import java.util.Scanner;

public class Problem16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter starting numer : ");
        int start = sc.nextInt();

        System.out.println("Enter ending numer : ");
        int end = sc.nextInt();
        System.out.println("Prime number are : ");

        for (int num = start; num <= end; num++) {
            int count = 0;

            for (int i = 1; i <= num; i++) {
                if (num % i == 0) {
                    count++;
                }

            }

            if (count == 2) {
                System.out.print(num + " ");
            }
        }
    }
}
