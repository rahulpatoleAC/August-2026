
// Count Vowels and Consonants
import java.util.Scanner;

public class Problem6 {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

      System.out.println("Enter the string : ");
      String a = sc.nextLine();

      int vowels = 0;
      int consonants = 0;

      a = a.toLowerCase();

      for (int i = 0; i < a.length(); i++) {
         char ch = a.charAt(i);

         if (ch >= 'a' && ch <= 'z') {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
               vowels++;
            } else {
               consonants++;
            }
         }
      }

      System.out.println("Vowels : " + vowels);
      System.out.println("Consonants : " + consonants);
      sc.close();
   }
}
