// Check for Palindrome
public class Problem2 {
    public static void main(String[] args) {
        String a = "racecar";
        String b = "";

        for (int i = a.length() - 1; i >= 0; i--) {
            b += a.charAt(i);
        }

        if (a.equals(b)) {
            System.out.println("Palidrome");
        } else {
            System.out.println("Not Palidrome");
        }

    }

}
