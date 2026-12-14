
// Check for Anagram
import java.util.Scanner;
import java.util.Arrays;

public class Problem14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first String: ");
        String str1 = sc.nextLine();

        System.out.println("Enter Second String: ");
        String str2 = sc.nextLine();

        // convert strings into lowercase
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();

        // converting strings into character arrays
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();

        // Sort both arrays
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // Compare both arrays
        if (Arrays.equals(arr1, arr2)) {
            System.out.println("Strings are Anagrams");
        } else {
            System.out.println("Stirings are not Anagrams");
        }

    }
}
