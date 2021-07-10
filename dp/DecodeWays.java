package dp;

import java.util.HashMap;
import java.util.Map;

/**
 * @author sarvo on 3/8/21.
 */
public class DecodeWays {

    Map<Integer, Integer> memo = new HashMap<>();

    public int numDecodings(String str) {
        if (str == null || str.length() == 0) {
            return 0;
        }

        return helper(0, str);
    }

    public int helper(int idx, String str) {

        if (memo.containsKey(idx)) {
            return memo.get(idx);
        }

        if (str.length() == idx) {
            return 1;
        }

        if (str.charAt(idx) == '0') {
            return 0;
        }

        if (str.length() - 1 == 1) {
            return 1;
        }

        int ans = helper(idx + 1, str);
        if (Integer.parseInt(str.substring(idx, idx + 2)) <= 26) {
            ans = ans + helper(idx + 2, str);
        }

        memo.put(idx, ans);

        return ans;
    }
}
