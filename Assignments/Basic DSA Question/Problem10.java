//Remove Duplicates from an Array
public class Problem10 {
    public static void main(String[] args) {

        int[] arr = { 10, 20, 10, 30, 20, 40 };

        int n = arr.length;

        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                if (arr[i] == arr[j]) {

                    for (int k = j; k < n - 1; k++) {
                        arr[k] = arr[k + 1];
                    }

                    n--;
                    j--;
                }
            }
        }

        System.out.println("Array after removing duplicates:");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }

}
