package practice;

import java.util.ArrayList;
import java.util.List;

/**
 * @author sarvo on 3/1/21.
 * <p>
 * https://www.geeksforgeeks.org/check-if-a-key-is-present-in-every-segment-of-size-k-in-an-array/
 */
public class KeyPresentInArray {

    // Driver Code
    public static void main(String args[]) {
        int arr[] = new int[]{3, 5, 2, 4, 9, 3, 1, 7, 3, 11, 12, 3, 4, 5};

        int x = 3, k = 3;
        int n = arr.length;
        if (findXInKWindowSize(n, arr, x, k))
            System.out.println("Yes");
        else
            System.out.println("No");
    }

    public static boolean findXInKWindowSize(int N, int[] arr, int x, int k) {
        if (N < k) {
            return false;
        }

        List<Integer> values = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            values.add(arr[i]);
            if (values.size() == k) {
                if (!values.contains(x)) {
                    return false;
                }

                values.clear();
            }
        }
        if (!values.contains(x)) {
            return false;
        }

        return true;
    }
}
