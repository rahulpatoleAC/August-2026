//Merge Two Arrays

import java.util.Scanner;

public class Problem8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first array size : ");
        int n1 = sc.nextInt();

        int[] arr1 = new int[n1];

        System.out.println("Enter first array elements :");
        for (int i = 0; i < n1; i++) {
            arr1[i] = sc.nextInt();
        }

        System.out.println("First array Element are : ");
        for (int i = 0; i < n1; i++) {
            System.out.print(arr1[i] + " ");
        }

        System.out.println("Enter second array size : ");
        int n2 = sc.nextInt();

        int[] arr2 = new int[n2];

        System.out.println("Enter second array elements :");
        for (int i = 0; i < n2; i++) {
            arr2[i] = sc.nextInt();
        }

        System.out.println("Second array Element are : ");
        for (int i = 0; i < n2; i++) {
            System.out.println(arr2[i] + " ");
        }

        int[] arr3 = new int[n1 + n2];

        // copy first array
        for (int i = 0; i < n1; i++) {
            arr3[i] = arr1[i];
        }

        // copy second array
        for (int i = 0; i < n2; i++) {
            arr3[n1 + i] = arr2[i];
        }

        System.out.println("Merged Array : ");

        for (int i = 0; i < arr3.length; i++) {
            System.out.print(arr3[i] + " ");
        }

        sc.close();
    }
}
