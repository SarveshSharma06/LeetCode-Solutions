package practice;

/**
 * @author sarvo on 3/1/21.
 * <p>
 * https://www.geeksforgeeks.org/move-negative-numbers-beginning-positive-end-constant-extra-space/
 * <p>
 * Examples :
 * <p>
 * Input: -12, 11, -13, -5, 6, -7, 5, -3, -6
 * Output: -12 -13 -5 -7 -3 -6 11 6 5
 */
public class NegativeAtStart {

    public static void rearrange(int[] arr) {
        int slow = 0;

        for (int fast = 0; fast < arr.length; fast++) {
            if (arr[fast] < 0) {
                if (fast != slow) {
                    int temp = arr[fast];
                    arr[fast] = arr[slow];
                    arr[slow] = temp;
                }
                slow++;
            }
        }
    }

    // A utility function to print an array
    static void printArray(int arr[], int n) {
        for (int i = 0; i < n; i++)
            System.out.print(arr[i] + " ");
    }

    // Driver code
    public static void main(String args[]) {
        int arr[] = {-12, 11, -13, -5, 6, -7, 5, -3, -6};
        int n = arr.length;

        rearrange(arr);
        printArray(arr, n);
    }
}
