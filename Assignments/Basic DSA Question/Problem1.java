//Reverse a String

public class Problem1 {
    public static void main(String[] args) {
        String a = "Rahul";
        String b = "";
        for (int i = a.length() - 1; i >= 0; i--) {
            b += a.charAt(i);
        }

        System.out.println("Reverse String : " + b);
    }
}